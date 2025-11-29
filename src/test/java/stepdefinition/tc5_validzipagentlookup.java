package stepdefinition;
import pageObject.Baseclass;
import pageObject.registerPage;
import pageObject.agentlookup;
import pageObject.login;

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

public class tc5_validzipagentlookup {

	
	@Given("user is in home page")
	public void user_is_in_home_page() throws InterruptedException {
	    Baseclass.launchBrowser();
	    Thread.sleep(2000);
	}
	
	@When("user login with valid details as {string} and {string}")
	public void user_login_with_valid_details_as_and(String mail, String psd) throws InterruptedException {
	    login.enterMail(mail);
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
	
	@When("user enters valid zipcode as {string}")
	public void user_enters_valid_zipcode_as(String zcode)  throws InterruptedException{
	     agentlookup.Searchzip(zcode);
	     Thread.sleep(2000);
	     agentlookup.zipbutton();
	     Thread.sleep(2000);
	}
	
	@Then("system displays the agent in particular state")
	public void system_displays_the_agent_in_particular_state() {
	    report.logger = report.extent.startTest("Valid zip test");
	    String expected = "12 8th Street, Suite B,Austin 78731";
	    WebElement check=Baseclass.driver.findElement(By.xpath("//*[@id=\"ext-gen15\"]/div/table/tbody/tr/td[4]/div"));
	    Actions actions = new Actions(Baseclass.driver);
	    actions.doubleClick(check).perform();
	    String actual = Baseclass.driver.findElement(By.xpath("//*[contains(text(),'78731')]")).getText();
	    try {
	    	if(actual.contains(expected)) {
	    	assertEquals(actual, expected);
	    	report.logger.log(LogStatus.PASS, "test is passed");
	    	Allure.step("Valid zip in agent lookup passed");
	    	}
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
