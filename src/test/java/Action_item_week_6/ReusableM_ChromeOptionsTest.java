package Action_item_week_6;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ReusableM_ChromeOptionsTest {
    public static void main(String[] args) {


        //Set up web driver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        WebDriver driver = new ChromeDriver();

        // Navigate to webmd home
        driver.navigate().to("https://www.webmd.com");

        //Scroll down to the element Trending Topics
        Static_Methods.ScrollByElement(driver,"//*[contains(text(),'Trending Topics')]", "Trending Topics");

        // Click "Back Pain" using click by visible text method
        Static_Methods.ClickByVisibleText(driver, "Back Pain", "Back Pain Link");

        //driver.quit();

    }//End of main
}//End of class
