package stepDefination;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import browser.Browser;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

public class Demo1 {
	
	@Given("Open the browser")
	public void open_the_browser() throws Exception {
		Browser.openBrowser();
	    
	}

	@When("User enter the URL")
	public void user_enter_the_url() throws Exception {
		Browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
	   
	}

	@Then("User verifies the {string} title")
	public void user_verifies_the_title(String string) throws Exception {
		HomePage.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
	}



}
