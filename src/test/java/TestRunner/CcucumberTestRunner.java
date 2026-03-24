package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(tags="@smoke",features= {"src/test/resources/Features"},
glue= {"stepDefinition"},
plugin = {
	    "pretty",
	    "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
	},

//		"html:target/htmlreport.html"},
monochrome = true)

public class CcucumberTestRunner extends AbstractTestNGCucumberTests {

}

