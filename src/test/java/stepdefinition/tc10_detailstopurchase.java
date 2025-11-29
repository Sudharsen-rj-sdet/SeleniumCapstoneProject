package stepdefinition;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import Utility.report;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.Baseclass;
import pageObject.autoquote;
import pageObject.login;

public class tc10_detailstopurchase {
	
	@Given("user visits website")
	public void user_visits_webiste() throws InterruptedException{
	    Baseclass.launchBrowser();
	    Thread.sleep(2000);
	}
	@When("he enters emailid as {string}")
	public void he_enters_emailid_as(String mail) throws InterruptedException {
		login.enterMail(mail);
		Thread.sleep(2000);
	    
	}
	
	@When("he enters password as {string}")
	public void he_enters_password_as(String psd) throws InterruptedException {
	    login.enterPassword(psd);
	    Thread.sleep(2000);
	    login.clickLogin();
	    Thread.sleep(2000);
	    login.clickDetails();
	    Thread.sleep(2000);
	 
	}
	
	@When("he selects auto quote to process")
	public void he_selects_auto_quote_to_process() throws InterruptedException {
		autoquote.selectAuto();
	    Thread.sleep(2000);
	
	}
	
	
	@When("he enters zipcode {string} and emailid {string} and vehicle {string}")
	public void he_enters_zipcode_and_emailid_and_vehicle(String pin, String mail_id, String vehicle) throws InterruptedException {
	    autoquote.enterZips(pin);
	    Thread.sleep(2000);
	    autoquote.enterMailid(mail_id);
	    Thread.sleep(2000);
	    autoquote.selectRadio1(vehicle);
	    Thread.sleep(2000);
	    autoquote.selectNext();
	    Thread.sleep(2000);
	}
	
	@When("he enters age {string} and gender {string} and Type {string}")
	public void he_enters_age_and_gender_and_Type(String age, String gender, String type) throws InterruptedException {
		autoquote.enterAge(age);
		Thread.sleep(2000);
	    autoquote.selectRadiogen(gender);
	    Thread.sleep(2000);
	    autoquote.selectType(type);
	    Thread.sleep(2000);
	    autoquote.selectNext();
	    Thread.sleep(2000);
	}
	
	@When("he enters year {string} and make and model and finanace as {string}")
	public void he_enters_year_and_make_and_model_and_finanace_as(String year,String finance) throws InterruptedException {
		autoquote.enterYear(year);
		Thread.sleep(2000);
		autoquote.selectMake();
		Thread.sleep(2000);
		autoquote.selectModel();
		Thread.sleep(2000);
		autoquote.selectFinance(finance);
		Thread.sleep(2000);
		autoquote.selectNext();
		Thread.sleep(2000);
		autoquote.selectPurchase();
		Thread.sleep(2000);
	    
	}
	@When("user enters card number as {string} and expiry as {string} and {string}")
	public void user_enters_card_number_as_and_expiry_as_and(String card, String day, String month) throws InterruptedException {
		autoquote.enterCardNumber(card);
		Thread.sleep(2000);
		autoquote.enterDate(day, month);
		Thread.sleep(2000);
		autoquote.finalPurchase();
		Thread.sleep(2000);
	    
	}
	@Then("user completes purchase quote")
	public void user_completes_purchase_quote() {
		report.logger=report.extent.startTest("Valid purchase details test");
		String expected = "Congratulations!" ;
		String actual=Baseclass.driver.findElement(By.xpath("//*[@id=\"content-main\"]/h1")).getText();
		try{
			assertEquals(actual, expected);
			report.logger.log(LogStatus.PASS, "test passed successfully");
			Allure.step("Valid purchase passed");
		}
		catch(AssertionError e) {
			report.logger.log(LogStatus.FAIL, "test failed");
			Allure.addAttachment("Valid purchase failed", e.getMessage());
			throw e;
			
		}
		finally {
			report.extent.endTest(report.logger);
	}
		Baseclass.closeBrowser();
	}
	}



