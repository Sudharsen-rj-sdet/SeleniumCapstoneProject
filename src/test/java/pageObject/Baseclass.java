package pageObject;


import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;


	public class Baseclass {

	    public static WebDriver driver;

	    public static void launchBrowser() {
	        driver = new EdgeDriver();
	        driver.get("http://demo.borland.com/InsuranceWebExtJS/index.jsf");
	        driver.manage().window().maximize();
	    }
	    
	    public static String before() {
	    	String check = driver.getCurrentUrl();
	    	return check;
	    }

	    public static void closeBrowser() {
	        if (driver != null) {
	            driver.quit();
	            driver=null;
	         
	        }
	    }
	}


