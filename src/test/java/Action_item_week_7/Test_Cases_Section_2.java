package Action_item_week_7;

import Reusable_Methods.Annotation_Methods;
import Reusable_Methods.Static_Methods_Logger;
import org.testng.annotations.Test;

public class Test_Cases_Section_2 extends Annotation_Methods {


    @Test
    public void TestCase4() throws InterruptedException {
        //Navigate to Capital One Website
        driver.navigate().to("https://www.capitalone.com");
        Thread.sleep(2000);
        //Click on Checking and Savings link
        Static_Methods_Logger.ClickMethod(driver,"//*[text()='Checking & Savings']","Accounts",logger);
        //Select the Kid and Teen option
        Static_Methods_Logger.ClickMethod(driver,"//*[@data-initial-value='Kid and teen']","Kid and Teen",logger);
        Thread.sleep(2000);
        //Click on Kids Savings
        Static_Methods_Logger.ClickMethod(driver,"//*[text()='Kids Savings']","Kids Savings",logger);
        Thread.sleep(2000);
        //Scroll down 500 pixels
        Static_Methods_Logger.ScrollByPixelsMethod(driver,750,logger);
        //Capture and print the result
        Thread.sleep(2500);
        String result = Static_Methods_Logger.GetTextMethod(driver,"//*[@class='grv-shr-lib-col']","Kids Savings text",logger);
        System.out.println("The Kids Savings text is: " + result);
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO," The Kids Savings text is " + result);

}//End of test case 4


    @Test
    public void TestCase5() throws InterruptedException {
        //Navigate to Capital One Website
        driver.navigate().to("https://www.capitalone.com");
        Thread.sleep(2000);
        //Store the login field xpath as a string variable
        String loginField = "//*[@aria-label='Username']";
        //Store the password field xpath as a string variable
        String passwordField = "//*[@aria-label='Password']";
        //Store the sing in button xpath as a string variable
        String signInButton = "//*[@value='Sign In']";
        //Enter username
        Static_Methods_Logger.SendKeysMethod(driver,loginField,"Test123","Login Field",logger);
        //Enter password
        Static_Methods_Logger.SendKeysMethod(driver,passwordField,"Test@1234","Password Field",logger);
        //Click on sign in button
        Static_Methods_Logger.ClickMethod(driver,signInButton,"Sign In Button",logger);
        //Capture and print the resulting error message
        Thread.sleep(2000);
        String result = Static_Methods_Logger.GetTextMethod(driver,"//*[@class='ci-message-page']","Error Message",logger);
        System.out.println("The error message is: " + result);
        logger.log(com.relevantcodes.extentreports.LogStatus.INFO," The error message is " + result);


    }//End of test case 5

}//End of class
