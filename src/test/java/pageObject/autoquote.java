package pageObject;

import java.time.Duration;
import java.util.List;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class autoquote {
	public static WebDriverWait wait = new WebDriverWait(Baseclass.driver, Duration.ofSeconds(20));
	
	public static void selectAuto() {
		Select quote = new Select(Baseclass.driver.findElement(By.id("quick-link:jump-menu")));
		quote.selectByIndex(1);
	}
	public static void enterZips(String pin) {
	   Baseclass.driver.findElement(By.id("autoquote:zipcode")).sendKeys(pin);
	}
	
	public static void enterMailid(String mail_id) {
		Baseclass.driver.findElement(By.name("autoquote:e-mail")).sendKeys(mail_id);
	}
	
	public static void selectRadio1(String vehicle) {
		List <WebElement> mylist = Baseclass.driver.findElements(By.name("autoquote:vehicle"));
		int count = mylist.size();
		for(int i=0;i<count;i++) {
			String value = mylist.get(i).getAttribute("value");
			if(value.equalsIgnoreCase(vehicle)) {
				mylist.get(i).click();
			}
		}
	
	}
	
	
	public static void selectNext() {
		Baseclass.driver.findElement(By.id("autoquote:next")).click();
	}
	
	
	public static void enterAge(String age) {
		WebElement agecheck =Baseclass.driver.findElement(By.id("autoquote:age"));
	     agecheck.clear();
		 agecheck.sendKeys(age);
	}
	
	public static void selectRadiogen(String gender) {
		List<WebElement> mygen= Baseclass.driver.findElements(By.name("autoquote:gender"));
		int count2 = mygen.size();
		for(int i=0;i<count2;i++) {
			String value=mygen.get(i).getAttribute("value");
			if(value.equalsIgnoreCase(gender)) {
				mygen.get(i).click();
			}
			
			
		}
	}
	public static void selectType(String type) {
		List<WebElement> mytypes = Baseclass.driver.findElements(By.name("autoquote:type"));
		int count4=mytypes.size();
		for(int i=0;i<count4;i++) {
			String value=mytypes.get(i).getAttribute("value");
			if(value.equalsIgnoreCase(type)) {
				mytypes.get(i).click();
			}
		}
	}
	
	public static void enterYear(String year) {
		int years = Integer.parseInt(year);
		if(years>1980 && years<2025) {
		WebElement check =Baseclass.driver.findElement(By.id("autoquote:year"));
		check.clear();
		check.sendKeys(year);
		
		
			
			
		}
	}
	
	public static void selectMake() throws InterruptedException {
	    WebElement inputField = Baseclass.driver.findElement(By.id("makeCombo"));
	    inputField.clear();  

	    WebElement dropdownTrigger = Baseclass.driver.findElement(By.id("ext-gen4"));
	    dropdownTrigger.click();

	    Thread.sleep(2000); 
	    List<WebElement> options = Baseclass.driver.findElements(By.cssSelector(".x-combo-list-item"));
	    Random rand = new Random();
	    int randomIndex = rand.nextInt(options.size());

	    WebElement randomOption = options.get(randomIndex);

	    randomOption.click(); 
	}



	
		
		
		
	   
		public static void selectModel() throws InterruptedException {
		    WebElement modelField = Baseclass.driver.findElement(By.id("modelCombo"));
		    modelField.sendKeys(""); 

		    WebElement dropdownTrigger = Baseclass.driver.findElement(By.id("ext-gen6"));
		    dropdownTrigger.click();  

		    Thread.sleep(2000);  
		    WebElement targetOption = Baseclass.driver.findElement(By.xpath("//*[@id='ext-gen12']/div[2]"));
		    Actions actions = new Actions(Baseclass.driver);
		    actions.moveToElement(targetOption).click().perform();
		}




	   

	
		
	
	public static void selectFinance(String finance) {
		List<WebElement> myfin = Baseclass.driver.findElements(By.name("autoquote:finInfo"));
		int count3=myfin.size();
		for(int i=0;i<count3;i++) {
			String value=myfin.get(i).getAttribute("value");
			if(value.equalsIgnoreCase(finance)) {
				myfin.get(i).click();
			}
		}
	}
	
	public static void selectNewQuote() {
		Baseclass.driver.findElement(By.id("quote-result:new-quote")).click();
	}
	
	public static void selectPurchase() {
		Baseclass.driver.findElement(By.id("quote-result:purchase-quote")).click();
	}
	
	public static void enterCardNumber(String card) {
       WebElement enternum= Baseclass.driver.findElement(By.id("purchaseQuote:cardnumber"));	
       enternum.sendKeys(card);
	}
	
	public static void enterDate(String day,String month) {
		String date=String.format("%s/%s", day,month);
		Baseclass.driver.findElement(By.id("purchaseQuote:expiration")).sendKeys(date);
		
	}
	
	public static void finalPurchase() {
		Baseclass.driver.findElement(By.id("purchaseQuote:purchase")).click();
	}
	

}
