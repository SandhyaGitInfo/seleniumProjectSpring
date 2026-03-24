package Pages;

import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class Login {

    private WebDriver driver;

    @Value("${url}")
    private String url;

    @Autowired
    public Login(WebDriver driver) {
        this.driver = driver;
    }

    public void testLaunch() {
    	    System.out.println("URL value: " + url);
    	    driver.get(url);
    	}
    }

