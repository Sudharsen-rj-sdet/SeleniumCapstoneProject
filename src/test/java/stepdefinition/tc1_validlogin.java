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


public class tc1_validlogin extends report {
	
	@Given("user is in login npage")
	public void user_is_in_login_npage() {
		Baseclass.launchBrowser();
		
	    
	}
	@When("he enters email as {string}")
	public void he_enters_email_as(String mail) throws InterruptedException {
		login.enterMail(mail);
		Thread.sleep(2000);
		
	}
	
	@When("password as {string}")
	public void password_as(String psd) throws InterruptedException {
		login.enterPassword(psd);
		Thread.sleep(2000);
		
	   
	}
	


@When("when he selects details")
public void when_he_selects_details() throws InterruptedException, IOException{
	login.clickLogin();
	login.clickDetails();
	Thread.sleep(2000);
    
}

@Then("system displays the details of user")
public void system_displays_the_details_of_user() throws InterruptedException{
	report.logger=report.extent.startTest("Login test");
	boolean expected = true;
	boolean actual=Baseclass.before().equalsIgnoreCase(login.Newurl());
	try{
		assertEquals(actual, expected);
		report.logger.log(LogStatus.PASS, "test passed successfully");
		Allure.step("Valid login passed");
	}
	catch(AssertionError e) {
	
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
