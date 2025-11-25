package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Member;
import java.lang.reflect.Method;

public class Annotation_Methods {

    public static WebDriver driver;
    public static ExtentReports reports; //this will create the report file
    public static ExtentTest logger; //this will define a test step and generate the logs under the test step

    @BeforeSuite
    public void setUpSuite(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        //define the report path here
        reports = new ExtentReports("src/html_report/Automation_Report.html",true);
    }//End of setUpSuite

    @AfterSuite
    public void PostActions(){
        driver.quit();
        //we need to end the logger/status for all tests
        reports.endTest(logger);
        //write everything to the report
        reports.flush();
    }//End of quitSuite

    @BeforeMethod
    public void captureTestName(Method methodName){
        //This method will capture the test name before every annotation method
        logger = reports.startTest(methodName.getName());
    }//End of before method


}//End of class
