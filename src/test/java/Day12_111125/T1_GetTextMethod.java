package Day12_111125;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.webextension.ExtensionPath;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_GetTextMethod {

    public static void main(String[] args) {

        //Set up web driver

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");

        WebDriver driver = new ChromeDriver(options);


        // Navigate to aol home
        driver.navigate().to("https://www.aol.com");

        // Enter keyword car on search field
        Static_Methods.SendKeysMethod(driver, "//*[@name='q']", "Cars", "Search Field'");

        //Click on search icon
        Static_Methods.ClickMethod(driver, "//*[@name='submitIcon']", "Search Icon");

        //Capture and print the search results
        String result = Static_Methods.GetTextMethod(driver, "//*[@class='dd fst lst']", "Search Results");
        String[] arrayResults = result.split(" ");
        System.out.println("Search number is:" + arrayResults[1]);

        driver.quit();


    }// end of main
}//end of class
