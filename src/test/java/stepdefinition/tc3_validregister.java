package stepdefinition;

import Utility.randomgenerator;
import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

import Utility.report;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.Baseclass;
import pageObject.login;
import pageObject.registerPage;

public class tc3_validregister {
	
		@Given("when user is in account page")
		public void when_user_is_in_account_page() throws InterruptedException {
	        Baseclass.launchBrowser();
	        Thread.sleep(2000);
	        registerPage.clickSignup();
	        Thread.sleep(2000);
		}
		
		@When("he enters  firstname {string}")
		public void he_enters_firstname(String user) throws InterruptedException {
		    registerPage.Firstname(user);
		    Thread.sleep(2000);
		    
		}
		
		@When("enter lastname {string}")
		public void enter_lastname(String pass) throws InterruptedException {
		    registerPage.lastname(pass);
		    Thread.sleep(2000);
		}
		
		@When("enter date of birth as {string}")
		public void enter_date_of_birth_as(String dob) throws InterruptedException {
		    registerPage.date(dob);
		    Thread.sleep(2000);
		}
		
		@When("enter email")
		public void enter_email() throws InterruptedException {
		    String generate = randomgenerator.generateRandomEmail();
		    registerPage.email(generate);
		    Thread.sleep(2000);
		}
		@When("enter mailing address {string}")
		public void enter_mailing_address(String street) throws InterruptedException {
		    registerPage.address(street);
		    Thread.sleep(2000);
		}
		
		@When("enter city {string}")
		public void enter_city(String City) throws InterruptedException {
		    registerPage.city(City);
		    Thread.sleep(2000);

		}
		
		@When("select state as {string}")
		public void select_state_as(String stat) throws InterruptedException {
		   registerPage.state(stat);
		   Thread.sleep(2000);
		}
		
		@When("enter postcode {string}")
		public void enter_postcode(String post) throws InterruptedException {
			registerPage.postcode(post);
			Thread.sleep(2000);
		}
		

        @When("enter password {string}")
        public void enter_password(String unique) throws InterruptedException {
 			registerPage.password(unique);
 			registerPage.clickLogin();
 			Thread.sleep(2000);
		}
		
		@Then("system displays successful account creation page")
		public void system_displays_successful_account_creation_page() throws InterruptedException
		{
			report.logger=report.extent.startTest("Valid register test");
			String expected = "Thank you for signup!" ;
			String actual=Baseclass.driver.findElement(By.xpath("//*[@id=\"content-main\"]/h1")).getText();
			try{
				assertEquals(actual, expected);
				report.logger.log(LogStatus.PASS, "test passed successfully");
				Allure.step("Valid register passed");
			}
			catch(AssertionError e) {
				e.getMessage();
				report.logger.log(LogStatus.FAIL, "test failed");
				Allure.addAttachment("Valid register failed",e.getMessage());
				throw e;
				
			}
			finally {
				report.extent.endTest(report.logger);
				Baseclass.closeBrowser();
			
		}
}
}
