package stepdefinition;
import Utility.randomgenerator;

import pageObject.Baseclass;
import pageObject.registerPage;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

import Utility.report;
import Utility.screenshot;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;

public class tc4_invalidregister {
	
	@Given("when user in create new page")
	public void when_user_in_create_new_page() throws InterruptedException{
	    Baseclass.launchBrowser();
	    Thread.sleep(2000);
	    registerPage.clickSignup();
	}
	
	@When("he enters invalid firstname {string}")
	public void he_enters_invalid_firstname(String user) throws InterruptedException {
	    registerPage.Firstname(user);
	    Thread.sleep(2000);
	    
	}
	
	@When("enter invalid lastname as {string}")
	public void enter_invalid_lastname_as(String pass) throws InterruptedException {
	    registerPage.lastname(pass);
	    Thread.sleep(2000);
	}
	
	@When("enter invalid dob as {string}")
	public void enter_invalid_dob_as(String dob) throws InterruptedException {
	    registerPage.date(dob);
	    Thread.sleep(2000);
	}
	
	@When("enter invalid mail")
	public void enter_invalid_mail() throws InterruptedException {
	    String gen = randomgenerator.generateRandomEmail();
	    registerPage.email(gen);
	    Thread.sleep(2000);
	}
	@When("enter invalid mailing address as {string}")
	public void enter_invalid_mailing_address_as(String street) throws InterruptedException {
	    registerPage.address(street);
	    Thread.sleep(2000);
	}
	
	@When("enter invalid city as {string}")
	public void enter_invalid_city_as(String City) throws InterruptedException {
	    registerPage.city(City);
	    Thread.sleep(2000);

	}
	
	@When("select invalid state as {string}")
	public void select_invalid_state_as(String stat) throws InterruptedException {
	   registerPage.state(stat);
	   Thread.sleep(2000);
	}
	
	@When("enter invalid pincode as {string}")
	public void enter_invalid_pincode_as(String post) throws InterruptedException {
		registerPage.postcode(post);
		Thread.sleep(2000);
	}
	

    @When("enter invalid password as {string}")
    public void enter_invalid_password_as(String unique) throws InterruptedException, IOException {
			registerPage.password(unique);
			registerPage.clickLogin();
			Thread.sleep(2000);
	}
	
	@Then("system display the error message as invalid credentials")
	public void system_display_the_error_message_as_invalid_credentials() throws InterruptedException,IOException 
	{
		report.logger=report.extent.startTest("Invalid register test");
		String expected = "Invalid register credentails" ;
		String actual=Baseclass.driver.findElement(By.xpath("//*[@id=\"content-main\"]/h1")).getText();
		try{
			assertEquals(actual, expected);
			report.logger.log(LogStatus.PASS, "test passed successfully");
			Allure.step("Valid register passed");
		}
		catch(AssertionError e) {
			screenshot.bugScreenshot(Baseclass.driver);
			report.logger.log(LogStatus.FAIL, "test failed");
			Allure.addAttachment("Valid register failed", e.getMessage());
			throw e;
			
		}
		finally {
			report.extent.endTest(report.logger);
			Baseclass.closeBrowser();
		
	}
	}


}
