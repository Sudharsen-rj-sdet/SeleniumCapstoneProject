package stepdefinition;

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
import pageObject.Baseclass;
import pageObject.agentlookup;
import pageObject.login;

public class tc7_validlastname {
	
	@Given("user in HOME page")
	public void user_in_HOME_page() throws InterruptedException{
		 Baseclass.launchBrowser();
		    Thread.sleep(2000);
	}
	
	@When("user login with DETAILS as {string} and {string}")
	public void user_login_with_DETAILS_as(String user, String psd) throws InterruptedException {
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
	@When("user enters last name as {string}")
	public void user_enters_last_name_as(String last) throws InterruptedException {
		agentlookup.SearchAgent(last);;
	     Thread.sleep(2000);
	     agentlookup.agentbutton();
	     Thread.sleep(2000);

	}
	
	@Then("system show the particular agent")
	public void system_show_the_particular_agent() {
	    report.logger = report.extent.startTest("Search by last name test");
	    String expected = "Jim Taylor";
	    
	    WebElement check = Baseclass.driver.findElement(By.xpath("//*[@id=\"ext-gen15\"]/div/table/tbody/tr/td[2]/div"));
	    Actions actions = new Actions(Baseclass.driver);
	    actions.doubleClick(check).perform();
	    
	    String actual = Baseclass.driver.findElement(By.xpath("//*[contains(text(),'Jim Taylor')]")).getText();
	    
	    
	    report.logger.log(LogStatus.INFO, "Expected value: " + expected);
	    report.logger.log(LogStatus.INFO, "Actual value: " + actual);

	    try {
	         
	            assertEquals(actual, expected);
	            report.logger.log(LogStatus.PASS, "Test passed successfully");
	            Allure.step("Valid last name passed");
	            
	    } catch (AssertionError e) {
	        report.logger.log(LogStatus.FAIL, "Test failed due to assertion error: ");
	        Allure.addAttachment("Valid last name failed ", e.getMessage());
	        throw e;
	    } finally {
	        report.extent.endTest(report.logger);  
	        Baseclass.closeBrowser();
	    }
	}

}
