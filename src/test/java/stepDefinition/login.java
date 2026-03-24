

	package stepDefinition;

	import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import io.cucumber.java.en.Given;
	import io.cucumber.java.en.Then;
	import io.cucumber.java.en.When;
	import Pages.Login;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Component;
	
	
	public class login {
		 @Autowired
		    Login login;

		 @Given("user is on login page")
		 public void user_is_on_login_page() {
		  
			 login.testLaunch();
		 }


		@When("user enter login page and password")
		public void user_enter_login_page_and_password() {
		    
		}

		@When("clicks on login button")
		public void clicks_on_login_button() {
		    // Write code here that turns the phrase above into concrete actions
		    throw new io.cucumber.java.PendingException();
		}

		@Then("user navigated to home page")
		public void user_navigated_to_home_page() {
		    // Write code here that turns the phrase above into concrete actions
		    throw new io.cucumber.java.PendingException();
		}

		@Then("close the browser")
		public void close_the_browser() {
		    // Write code here that turns the phrase above into concrete actions
		    throw new io.cucumber.java.PendingException();
		}



	}


