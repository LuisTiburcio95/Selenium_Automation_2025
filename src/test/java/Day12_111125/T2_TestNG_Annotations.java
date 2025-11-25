package Day12_111125;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class T2_TestNG_Annotations {

    //Declare the global variables outside the methods so that it can be reusable with other annotation methods
    WebDriver driver;

    @BeforeSuite
    public void setUpDriver(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }//End of setUpDriver

    @AfterSuite
    public void quitDriver(){
        driver.quit();
    }//End of quitDriver

    @Test(priority = 1)
    public void TC1_BingSearchTest(){
        //Navigate to bing home
        driver.navigate().to("https://www.bing.com");
        //Enter cars on search field
        Static_Methods.SendKeysMethod(driver,"//*[@name='q']","Cars","Search Field");
        //Click on search icon
        Static_Methods.ClickMethod(driver,"//*[@id='search_icon']","Search Icon");
    }//End of test 1

    @Test(priority = 2)
    public void TC2_CaptureCoPilotInfo(){
        //Navigate to bing home
        driver.navigate().to("https://www.bing.com");
        //Click on copilot icon
        Static_Methods.ClickMethod(driver,"//*[@class='customIcon']","CoPilot Icon");
        //Capture and print the copilot info
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        String result = Static_Methods.GetTextMethod(driver,"//*[@class='text-xl']","CoPilot Info");
        System.out.println("CoPilot info: " + result);
    }//End of test 2

}//End of class
