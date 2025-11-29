package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

import Utility.report;
import Utility.screenshot;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.Baseclass;
import pageObject.autoquote;
import pageObject.login;

public class tc8_invalidzipinautoquote {
	
	
	@Given("user is in home page to login")
	public void user_is_in_home_page_to_login() throws InterruptedException{
	    Baseclass.launchBrowser();
	    Thread.sleep(2000);
	}
	@When("he enters valid mailid as {string}")
	public void he_enters_valid_mailid_as(String mail) throws InterruptedException {
		login.enterMail(mail);
		Thread.sleep(2000);
	    
	}
	
	@When("he enters valid pass as {string}")
	public void he_enters_valid_pass_as(String psd) throws InterruptedException {
	    login.enterPassword(psd);
	    Thread.sleep(2000);
	    login.clickLogin();
	    Thread.sleep(2000);
	    login.clickDetails();
	    Thread.sleep(2000);
	 
	}
	
	@When("he selects auto quote")
	public void he_selects_auto_quote() throws InterruptedException {
	    autoquote.selectAuto();
	    Thread.sleep(2000);
	}
	
	@When("he enters invalid zip {string} and mail {string} and vehicle {string}")
	public void he_enters_invalid_zip_and_mail_and_vehicle(String pin, String mail_id, String vehicle) throws InterruptedException
	{
	    autoquote.enterZips(pin);
	    Thread.sleep(2000);
	    autoquote.enterMailid(mail_id);
	    Thread.sleep(2000);
	    autoquote.selectRadio1(vehicle);
	    Thread.sleep(2000);
	}
	@Then("system display error")
	public void system_display_error() throws InterruptedException, IOException{
	    screenshot.bugScreenshot(Baseclass.driver);
	    report.logger = report.extent.startTest("Invalid zip test in auto quote");
	    autoquote.selectNext();
	    Thread.sleep(2000);
	    String expected = "Invalid zipcode entered";
	    String actual = Baseclass.driver.findElement(By.xpath("//*[@id=\"content-main\"]/p")).getText();
	    try {
	    	assertEquals(actual, expected);
	    	report.logger.log(LogStatus.PASS, "test is passed");
	    	Allure.step("Valid zip code passed");
	    	
	    }
	    catch(AssertionError e) {
	    	report.logger.log(LogStatus.FAIL, "test failed");
	    	Allure.addAttachment("Valid zip code failed", e.getMessage());
	    	throw e;
	    	
	    }
	    finally {
	    	report.extent.endTest(report.logger);
	    	Baseclass.closeBrowser();
	    }
	    
		
	}
	
	
	
	




	

}
