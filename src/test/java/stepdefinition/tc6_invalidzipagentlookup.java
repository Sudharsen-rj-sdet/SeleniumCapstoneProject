package stepdefinition;

import pageObject.Baseclass;
import pageObject.login;
import pageObject.agentlookup;
import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

import Utility.report;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;


public class tc6_invalidzipagentlookup {
	
	@Given("user in home page")
	public void user_in_home_page() throws InterruptedException{
		 Baseclass.launchBrowser();
		    Thread.sleep(2000);
	}
	
	@When("user login with details as {string} and {string}")
	public void user_login_with_details_as_and(String user, String psd) throws InterruptedException {
	    login.enterMail(user);
	    Thread.sleep(2000);
	    login.enterPassword(psd);
	    Thread.sleep(2000);
	    login.clickLogin();
	    Thread.sleep(2000);
	    login.clickDetails();
	    Thread.sleep(2000);
	    agentlookup.Clickdropdown();
	    Thread.sleep(2000);
	
	    
	}
	@When("user enters invalid zipcode as {string}")
	public void user_enters_invalid_zipcode_as(String zcode) throws InterruptedException {
		agentlookup.Searchzip(zcode);
	     Thread.sleep(2000);
	     agentlookup.zipbutton();
	     Thread.sleep(2000);

	}
	
	@Then("system display message as not avaiable")
	public void system_display_message_as_not_avaiable() {
		report.logger = report.extent.startTest("Invalid zip test");
	    String expected = "Could not retrieve Agents with given Zip Code, here is the list of all available Agents";
	    String actual =Baseclass.driver.findElement(By.xpath("//*[contains(text(),'Could')]")).getText();
	    
	    try {
	    	assertEquals(actual, expected);
	    	report.logger.log(LogStatus.PASS, "test is passed");
	    	Allure.step("Valid zip in agent lookup passed");
	 
	    }
	    catch(AssertionError e) {
	    	report.logger.log(LogStatus.FAIL, "test failed");
	    	Allure.addAttachment("Valid zip in agent lookup failed", e.getMessage());
	    	throw e;
	    	
	    }
	    finally {
	    	report.extent.endTest(report.logger);
	    	Baseclass.closeBrowser();
	    }
	    
	}



	

}
