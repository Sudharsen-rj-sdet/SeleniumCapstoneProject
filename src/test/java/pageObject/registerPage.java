package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class registerPage {

    public static WebDriverWait wait = new WebDriverWait(Baseclass.driver, Duration.ofSeconds(40));

    public static void clickSignup() {
     //   WebElement signupbutton = wait.until(ExpectedConditions.elementToBeClickable(By.id("login-form:signup")));
    	
 // WebElement signupbutton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@src='images/signup.gif']")));

    	Baseclass.driver.findElement(By.id("login-form:signup")).click();
    }

    public static void Firstname(String user) {
        Baseclass.driver.findElement(By.id("signup:fname")).sendKeys(user);
    }

    public static void lastname(String pass) {
       Baseclass.driver.findElement(By.id("signup:lname")).sendKeys(pass);
        
    }

    public static void date(String dob) {
        Baseclass.driver.findElement(By.name("BirthDate")).sendKeys(dob);
    }

    public static void email(String mail) {
        Baseclass.driver.findElement(By.id("signup:email")).sendKeys(mail);
        
    }

    public static void address(String street) {
        Baseclass.driver.findElement(By.id("signup:street")).sendKeys(street);
       
    }

    public static void city(String City) {
        Baseclass.driver.findElement(By.id("signup:city")).sendKeys(City);
        
    }

    public static void state(String stat) {
        
        Select stateSelect = new Select(Baseclass.driver.findElement(By.id("signup:state")));
        stateSelect.selectByVisibleText(stat);
    }

    public static void postcode(String post) {
        Baseclass.driver.findElement(By.id("signup:zip")).sendKeys(post);
    }

    public static void password(String unique) {
        Baseclass.driver.findElement(By.name("signup:password")).sendKeys(unique);
        
    }

    public static void clickLogin() {
        Baseclass.driver.findElement(By.id("signup:signup")).click();
 
    }
}
