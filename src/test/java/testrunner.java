import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"features/login.feature","features/register.feature","features/agentlookup.feature","features/autoquote.feature"},glue= {"stepdefinition"},plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "json:target/cucumber.json",
        "io.qameta.allure.cucumber6jvm.AllureCucumber6Jvm"  
    },
    monochrome = true)
public class testrunner extends AbstractTestNGCucumberTests{

}
