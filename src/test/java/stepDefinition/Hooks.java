package stepDefinition;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import applicationManager.MyScreenRecorder;

import java.awt.*;
import java.io.*;

 
public class Hooks {

    @Autowired
    WebDriver driver;

    @Value("${video.path:videos}")
    String videoPath;

    private MyScreenRecorder recorder;
    private File videoDir;
    private boolean isRecording = false;   // ✅ track state

    @Before
    public void setUp(Scenario scenario) throws Exception {
    	
    	System.setProperty("java.awt.headless", "false"); // ✅ force UI mode

        // ✅ Handle headless mode
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("⚠ Running in headless mode - skipping recording");
            return;
        }

        // ✅ Create video directory
        videoDir = new File(videoPath);
        if (!videoDir.exists()) {
            videoDir.mkdirs();
        }
        
     // ✅ Scenario name + timestamp (avoid overwrite)
        String scenarioName = scenario.getName()
                .replaceAll("[^a-zA-Z0-9]", "_")
                + "_" + System.currentTimeMillis();

        // ✅ Start recording
        GraphicsConfiguration gc = GraphicsEnvironment
                .getLocalGraphicsEnvironment()
                .getDefaultScreenDevice()
                .getDefaultConfiguration();

        recorder = new MyScreenRecorder(gc, videoDir, scenarioName);
        recorder.start();
        isRecording = true;

        System.out.println("🎥 Recording started: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) throws Exception {

        // ✅ Stop recording safely
        if (isRecording && recorder != null) {
            recorder.stop();
            System.out.println("🎥 Recording stopped: " + scenario.getName());
        }

        Thread.sleep(1000);

        // ✅ Safe video fetch
        File video = getLatestVideo(videoDir);

        if (scenario.isFailed()) {

            // 📸 Screenshot
            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                Allure.addAttachment("Failure Screenshot", new ByteArrayInputStream(screenshot));
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
            }

            // 🎥 Attach video if available
            if (video != null && video.exists() && video.length() > 0) {

                byte[] videoBytes = java.nio.file.Files.readAllBytes(video.toPath());

                Allure.addAttachment(
                        "Execution Video - " + video.getName(),
                        "video/avi",
                        new ByteArrayInputStream(videoBytes),
                        ".avi"
                );
            }
        }

        // ✅ Quit driver safely
        if (driver != null) {
            driver.quit();
        }
    }

    // ✅ Safe method (no NPE)
    private File getLatestVideo(File dir) {

        if (dir == null || !dir.exists()) {
            return null;
        }

        File[] files = dir.listFiles((d, name) -> name.endsWith(".avi"));

        if (files == null || files.length == 0) {
            return null;
        }

        File latest = files[0];

        for (File f : files) {
            if (f.lastModified() > latest.lastModified()) {
                latest = f;
            }
        }

        return latest;
    }
}