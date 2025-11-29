package stepdefinition;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;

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

public class tc12_newquote {
	@Given("user is in start page")
	public void user_is_in_start_page() throws InterruptedException {
	    Baseclass.launchBrowser();
	    Thread.sleep(2000);
	}
	
	@When("he logged in and enters getinstantquote details")
	public void he_logged_in_and_enters_getinstantquote_details() throws InterruptedException {
	    login.enterMail("rjsudharsen2004@gmail.com");
	    Thread.sleep(2000);
	    login.enterPassword("sudharsen");
	    Thread.sleep(2000);
	    login.clickLogin();
	    Thread.sleep(2000);
	    login.clickDetails();
	    autoquote.selectAuto();
	    Thread.sleep(2000);
	    autoquote.enterZips("78731");
	    Thread.sleep(2000);
	    autoquote.enterMailid("rjsudharsen2004@gmail.com");
	    Thread.sleep(2000);
	    autoquote.selectRadio1("Truck");
	    Thread.sleep(2000);
	    autoquote.selectNext();
	    Thread.sleep(2000);
	    
	}
	
	@When("he enters Instant Auto Quote")
	public void he_enters_Instant_Auto_Quote() throws InterruptedException {
		autoquote.enterAge("36");
		Thread.sleep(2000);
		autoquote.selectRadiogen("Male");
		Thread.sleep(2000);
		autoquote.selectType("Excellent");
		Thread.sleep(2000);
		autoquote.selectNext();
		Thread.sleep(2000);
	}
	
	@When("he enters Instant Auto Quote Last")
	public void he_enters_Instant_Auto_Quote_Last() throws InterruptedException {
		autoquote.enterYear("2004");
	    Thread.sleep(2000);
	    autoquote.selectMake();
	    Thread.sleep(2000);
	    autoquote.selectModel();
	    Thread.sleep(2000);
	    autoquote.selectFinance("Own");
	    Thread.sleep(2000);
	    autoquote.selectNext();
	    Thread.sleep(2000);
		

	}

	@Then("system displays to create new quote")
	public void system_displays_to_create_new_quote() throws InterruptedException {
	    autoquote.selectNewQuote();
	    Thread.sleep(2000);
	    report.logger=report.extent.startTest("New Quote test");
		String expected = "Get Instant Auto Quote" ;
		String actual=Baseclass.driver.findElement(By.xpath("//*[@id=\"autoquote\"]/fieldset/legend")).getText();
		try{
			assertEquals(actual, expected);
			report.logger.log(LogStatus.PASS, "test passed successfully");
			Allure.step("New quote passed");
		}
		catch(AssertionError e) {
			report.logger.log(LogStatus.FAIL, "test failed");
			Allure.addAttachment("New quote failed", e.getMessage());
			throw e;
			
		}
		finally {
			report.extent.endTest(report.logger);
			Baseclass.closeBrowser();
	}
	}

	
	

}
