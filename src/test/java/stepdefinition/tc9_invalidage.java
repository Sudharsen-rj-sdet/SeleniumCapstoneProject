package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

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

public class tc9_invalidage{
	
	@Given("user in home page to start")
	public void user_in_home_page_to_start() throws InterruptedException{
	    Baseclass.launchBrowser();
	    Thread.sleep(2000);
	}
	@When("he types mail {string}")
	public void he_types_mail(String mail) throws InterruptedException {
		login.enterMail(mail);
		Thread.sleep(2000);
	    
	}
	
	@When("he types password {string}")
	public void he_types_password(String psd) throws InterruptedException {
	    login.enterPassword(psd);
	    Thread.sleep(2000);
	    login.clickLogin();
	    Thread.sleep(2000);
	    login.clickDetails();
	    Thread.sleep(2000);
	 
	}
	
	@When("he selects autoquote from dropdown")
	public void he_selects_autoquote_from_dropdown() throws InterruptedException {
		autoquote.selectAuto();
	    Thread.sleep(2000);
	    
	}
	
	
	
	@When("he enters valid zip {string} and mail {string} and vehicle {string}")
	public void he_enters_valid_zip_and_mail_and_vehicle(String pin, String mail_id, String vehicle) throws InterruptedException
	{
	    autoquote.enterZips(pin);
	    Thread.sleep(2000);
	    autoquote.enterMailid(mail_id);
	    Thread.sleep(2000);
	    autoquote.selectRadio1(vehicle);
	    Thread.sleep(2000);
	    autoquote.selectNext();
	    Thread.sleep(2000);
	}
	
	@When("he enters invalid age {string} and gender {string} and driving record {string}")
	public void he_enters_invalid_age_and_gender_and_driving_record(String age,String gender,String type) throws InterruptedException {
		autoquote.enterAge(age);
		Thread.sleep(2000);
		autoquote.selectRadiogen(gender);
		Thread.sleep(2000);
		autoquote.selectType(type);
		Thread.sleep(2000);
		
		
		
	}
	@Then("system display age as error")
	public void system_display_age_as_error() throws InterruptedException, IOException{
	    screenshot.bugScreenshot(Baseclass.driver);
	    report.logger = report.extent.startTest("Invalid age in auto quote");
	    autoquote.selectNext();
	    Thread.sleep(2000);
	    String expected = "Invalid age entered";
	    String actual = Baseclass.driver.findElement(By.xpath("//*[@id=\"content-main\"]/p")).getText();
	    try {
	    	assertEquals(actual, expected);
	    	report.logger.log(LogStatus.PASS, "test is passed");
	    	Allure.step("Valid age passed");
	    	
	    }
	    catch(AssertionError e) {
	    	report.logger.log(LogStatus.FAIL, "test failed");
	    	Allure.addAttachment("Valid age failed", e.getMessage());
	    	throw e;
	    	
	    }
	    finally {
	    	report.extent.endTest(report.logger);
	    	Baseclass.closeBrowser();
	    }
	    
	}
}