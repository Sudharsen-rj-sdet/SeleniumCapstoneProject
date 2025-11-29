package pageObject;
import pageObject.Baseclass;

import org.openqa.selenium.By;

public class login {
	
	public static void enterMail(String mail) {
		Baseclass.driver.findElement(By.id("login-form:email")).sendKeys(mail);
	}
	
	public static  void enterPassword(String psd) {
		Baseclass.driver.findElement(By.id("login-form:password")).sendKeys(psd);
	}

	public static void clickLogin() {
		Baseclass.driver.findElement(By.className("cbutton")).click();
	}
	
	public static void clickDetails() {
		Baseclass.driver.findElement(By.id("logout-form:details")).click();
	}
	
	public static String Newurl() {
		String newurl =Baseclass.driver.getCurrentUrl();
		return newurl;
	}
	


}
