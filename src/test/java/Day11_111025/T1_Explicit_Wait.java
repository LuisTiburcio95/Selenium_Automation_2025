package Day11_111025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class T1_Explicit_Wait {
    public static void main(String[] args) {

        //Set up your webdriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Navigate to bing home
        driver.navigate().to ("https://www.bing.com");

        //Set up your explicit wait here to set your wait limit
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        //Search for a keyword on bing search field
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@name='q']"))).get(0).sendKeys("cars");
        //Click on search icon
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='search_icon']"))).click();
        //Capture the search number and print it
        //String searchResult = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='sb_count']"))).getText();
        //System.out.println("Seacrh result is " + searchResult );

    }// end of main
}// end of class
