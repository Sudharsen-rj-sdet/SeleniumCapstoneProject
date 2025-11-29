package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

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

public class tc11_invalidpurchasedetails {
	@Given("user logged in")
	public void user_logged_in() throws InterruptedException {
		Baseclass.launchBrowser();
	    Thread.sleep(2000);
	    login.enterMail("rjsudharsen2004@gmail.com");
		Thread.sleep(2000);
		login.enterPassword("sudharsen");
	    Thread.sleep(2000);
	    login.clickLogin();
	    Thread.sleep(2000);
	    login.clickDetails();
	    Thread.sleep(2000);
	}
	@When("he selects auto quote from dropdown selection")
	public void he_selects_auto_quote_from_dropdown_selection() throws InterruptedException {
		autoquote.selectAuto();
	    Thread.sleep(2000);
	}
	
	@When("he enters Zip and Mail and Vehicle")
	public void he_enters_Zip_and_Mail_and_Vehicle() throws InterruptedException {
	    autoquote.enterZips("78731");
	    Thread.sleep(2000);
	    autoquote.enterMailid("rjsudharsen2004@gmail.com");
	    Thread.sleep(2000);
	    autoquote.selectRadio1("Truck");
	    Thread.sleep(2000);
	    autoquote.selectNext();
	    Thread.sleep(2000);
	}
	
	@When("he selects invalid age , gender and type")
	public void he_selects_invalid_age_gender_and_type() throws InterruptedException {
		autoquote.enterAge("0");
		Thread.sleep(2000);
		autoquote.selectRadiogen("Male");
		Thread.sleep(2000);
		autoquote.selectType("Excellent");
		Thread.sleep(2000);
		autoquote.selectNext();
		Thread.sleep(2000);
	   
	}
	@When("he enters year,make,model and finance")
	public void he_enters_invalid_year_make_model_and_finance() throws InterruptedException {
	    autoquote.enterYear("2001");
	    Thread.sleep(2000);
	    autoquote.selectMake();
	    Thread.sleep(2000);
	    autoquote.selectModel();
	    Thread.sleep(2000);
	    autoquote.selectFinance("Lease");
	    Thread.sleep(2000);
	    autoquote.selectNext();
	    Thread.sleep(2000);
	    autoquote.selectPurchase();
	    Thread.sleep(2000);
	    
	}
	
	@When("user enters invalid cardnumber details")
	public void user_enters_invalid_cardnumber_details() throws InterruptedException, IOException {
	   autoquote.enterCardNumber("2345 3333 4567 5555");
	   Thread.sleep(2000);
		   autoquote.enterDate("00", "00");
		   Thread.sleep(2000);
		   
	   autoquote.finalPurchase();
	   Thread.sleep(2000);
	}
	
	@Then("system displays purchase failed")
	public void system_displays_purchase_failed() throws IOException {
		report.logger=report.extent.startTest("Invalid purchase details test");
		String expected = "Purchase failed , please try again" ;
		String actual=Baseclass.driver.findElement(By.xpath("//*[@id=\"content-main\"]/h1")).getText();
		try{
			assertEquals(actual, expected);
			report.logger.log(LogStatus.PASS, "test passed successfully");
			Allure.step("Valid purchase passed");
		}
		catch(AssertionError e) {
			screenshot.bugScreenshot(Baseclass.driver);
			report.logger.log(LogStatus.FAIL, "test failed");
			Allure.addAttachment("Valid purchase failed", e.getMessage());
			throw e;
			
		}
		finally {
			report.extent.endTest(report.logger);
			Baseclass.closeBrowser();
	}

	}

}
