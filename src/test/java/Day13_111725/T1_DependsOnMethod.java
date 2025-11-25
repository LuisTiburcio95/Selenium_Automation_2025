package Day13_111725;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class T1_DependsOnMethod {

    WebDriver driver;

    @BeforeSuite
    public void setUpDriver(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterSuite
    public void quitDriver(){
        driver.quit();
    }

    @Test
    public void BingSearchTest(){
        //Navigate to bing home
        driver.navigate().to("https://www.bing.com");
        // Enter cars on search field
        Static_Methods.SendKeysMethod(driver,"//*[@name='q']","Cars","Search Field");
        //Click on search icon
        Static_Methods.ClickMethod(driver,"//*[@id='search_icon']","Search Icon");
    }//End of test 1

    @Test (dependsOnMethods = "BingSearchTest")
    public void searchResultsPageTest(){
        //Click on search tab
        Static_Methods.ClickMethod(driver,"//*[@id='b-scopeListItem-copilotsearch']","Search Tab");
        //Capture the generate by ai text
        String result = Static_Methods.GetTextMethod(driver,"//*[@class='b_cs_disclaimer']","Generate by AI text");
        System.out.println("Search results text: " + result);
    }//End of test 2

}//End of class
