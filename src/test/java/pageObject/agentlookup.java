package pageObject;

import pageObject.Baseclass;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class agentlookup {


	public static void Clickdropdown() {
		Select check = new Select(Baseclass.driver.findElement(By.id("quick-link:jump-menu")));
		check.selectByVisibleText("Agent Lookup");
	}
	
	public static void Searchzip(String zcode) {
		Baseclass.driver.findElement(By.id("zip-search:zipcode")).sendKeys(zcode);
	}
	
	public static void zipbutton() {
		Baseclass.driver.findElement(By.id("zip-search:search-zipcode")).click();
	}
	
	public static void agentbutton() {
		Baseclass.driver.findElement(By.id("name-search:search-name")).click();
	}
	
	public static void allbutton() {
		Baseclass.driver.findElement(By.id("show-all:search-all")).click();
	}
	
	public static void SearchAgent (String last) {
		Baseclass.driver.findElement(By.id("name-search:lastName")).sendKeys(last);
	}
	
	public static void Allagents() {
		Baseclass.driver.findElement(By.id("show-all:search-all")).click();
	}
	
	public static void NewWindow() {
		Baseclass.driver.findElement(By.name("link-door")).click();
	}
	

}
