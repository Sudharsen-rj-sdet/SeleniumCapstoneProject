package Utility;

import org.testng.annotations.Test;

import Utility.report;
import Utility.screenshot;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import org.testng.annotations.BeforeSuite;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

public class report {
	public static ExtentReports extent;
	public static ExtentTest logger;
	
	@BeforeMethod
    public void beforeMethod(ITestResult result) {
        // Start a new test for each method
        logger = extent.startTest(result.getMethod().getMethodName()); 
	}
	
	
	@AfterMethod
	  public void getResult(ITestResult result)
	  {
	      if(result.getStatus() == ITestResult.FAILURE)
	      {
	          logger.log(LogStatus.FAIL, "Test is failed");
	          
	      }
	      else if(result.getStatus() == ITestResult.SUCCESS)
	      {
	          logger.log(LogStatus.PASS, "Test is pass");
	      }
	      else if(result.getStatus() == ITestResult.SKIP)
	      {
	          logger.log(LogStatus.SKIP, "Test is skip");
	      }
	      extent.endTest(logger);
	  }
  @BeforeSuite
  public void beforeSuite() {
	  extent=new ExtentReports("C:\\Users\\Administrator\\Documents\\selenium demo\\Insurance\\report\\capstonereport.html",true);
  }

  @AfterSuite
  public void afterSuite() {
	  extent.flush();
	  extent.close();
  }
}