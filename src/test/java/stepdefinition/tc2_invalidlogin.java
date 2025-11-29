package stepdefinition;


import pageObject.Baseclass;
import pageObject.login;
import Utility.report;
import Utility.screenshot;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;


public class tc2_invalidlogin extends report {
	
	@Given("user in login page")
	public void user_in_login_page() {
		Baseclass.launchBrowser();
		
	    
	}
	@When("he enters invalid email as {string}")
	public void he_enters_invalid_email_as(String mail) throws InterruptedException {
		login.enterMail(mail);
		Thread.sleep(2000);
		
	}
	
	@When("invalid password as {string}")
	public void invalid_password_as(String psd) throws InterruptedException {
		login.enterPassword(psd);
		Thread.sleep(2000);
		
	   
	}
	


@When("when he click details")
public void when_he_click_details() throws InterruptedException, IOException{
	login.clickLogin();
	Thread.sleep(2000);
	login.clickDetails();
	Thread.sleep(2000);
    
}

@Then("system displays the error message")
public void system_displays_the_error_message() throws InterruptedException, IOException{
	report.logger=report.extent.startTest("Invalid Login test");
	String expected="Non-existing email,please try again";
	String actual=Baseclass.driver.findElement(By.xpath("//*[@id=\"content\"]/h1")).getText();
	try{
		assertEquals(actual, expected);
		report.logger.log(LogStatus.PASS, "test passed successfully");
		Allure.step("Valid login passed");
	}
	catch(AssertionError e) {
		screenshot.bugScreenshot(Baseclass.driver);
		report.logger.log(LogStatus.FAIL, "test failed");
		Allure.addAttachment("Valid login failed", e.getMessage());
		throw e;
		
	}
	finally {
		report.extent.endTest(report.logger);
        Baseclass.closeBrowser();
 
		
	}
	
}



}
