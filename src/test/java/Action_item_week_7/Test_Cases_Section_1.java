package Action_item_week_7;

import Reusable_Methods.Annotation_Methods;
import Reusable_Methods.Static_Methods;
import Reusable_Methods.Static_Methods_Logger;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

public class Test_Cases_Section_1 extends Annotation_Methods {


@Test
    public void TestCase1() throws InterruptedException {

    //Navigate to Capital One Website
    driver.navigate().to("https://www.capitalone.com");
    Thread.sleep(2000);
    //Click on "Help Center" link
    Static_Methods_Logger.ClickMethod(driver,"//*[@id='unav-l1-helpcenter']","Help Center",logger);
    //Click on "Bank accounts" link
    Static_Methods_Logger.ClickMethod(driver,"//*[@data-initial-value='Get help with banking']","Get help with banking",logger);
    //Expand the filter by Topic
    Thread.sleep(2000);
    //Select "Activate your debit card" for example
    Static_Methods_Logger.ClickMethod(driver,"//*[@class='article-tile-card stretched-link']","Activate your debit card",logger);
    //Capture and print the first result text
    String result = Static_Methods_Logger.GetTextMethod(driver,"//*[@class='grv-shr-lib-font articleBodyContent ng-star-inserted']","First Result Text",logger);
    System.out.println("The first result text is: " + result);
    logger.log(LogStatus.INFO," The first result text is: " + result);

    }//End of test case 1

    @Test
    public void TestCase2() throws InterruptedException {
        //Navigate to Capital One Website
        driver.navigate().to("https://www.capitalone.com");
        Thread.sleep(2000);
        //Click on Checking and Savings link
        Static_Methods_Logger.ClickMethod(driver,"//*[text()='Checking & Savings']","Accounts",logger);
        //Scroll down 700 pixels
        Static_Methods_Logger.ScrollByPixelsMethod(driver,700,logger);
        Thread.sleep(2500);
        //Click on 360 Performance Savings link
        Static_Methods_Logger.ClickMethod(driver,"//*[text()=' 360 Performance Savings ']","360 Performance Savings",logger);
        Thread.sleep(2500);
        //Click on Open Account button
        Static_Methods_Logger.ClickMethod(driver,"//*[@class='cta ng-star-inserted']","Open Account",logger);
        //Capture and print the result
        String result = Static_Methods_Logger.GetTextMethod(driver,"//*[@class='progress-title-group']","Account Open text",logger);
        System.out.println("The account open text is: " + result);
        logger.log(LogStatus.INFO," The account open text is: " + result);

    }//End of test case 2

    @Test
    public void TestCase3() throws InterruptedException {
        //Navigate to Capital One Website@
        driver.navigate().to("https://www.capitalone.com");
        Thread.sleep(2000);
        //Click on the search icon
        Static_Methods_Logger.ClickMethod(driver,"//*[@id='unav-l1-search']","Search Icon",logger);
        Thread.sleep(2000);
        //Type Money & life program in the search field
        Static_Methods_Logger.SendKeysMethod(driver,"//*[@name='qt']"," The Money & life program","Search Field",logger);
        Thread.sleep(2500);
        //Select the first option from the list
        Static_Methods_Logger.ClickMethod(driver,"//*[@id='searchterm-0']","First Option",logger);
        //Click on the first link
        Static_Methods_Logger.ClickMethod(driver,"//*[@class='grv-shr-lib-text__body--medium headline']","First Search Result",logger);
        String result = Static_Methods_Logger.GetTextMethod(driver,"//*[@class='headline body_gray_text pad_top']","Application text",logger);
        System.out.println("The application text is: " + result);
        logger.log(LogStatus.INFO," The application text is: " + result);

    }//End of test case 3

}//End of class
