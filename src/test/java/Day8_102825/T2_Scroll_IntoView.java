package Day8_102825;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_Scroll_IntoView {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window(). maximize();
        //navigate to mortgagecalculator home page
        driver.navigate().to("http://www.mortgagecalculator.org");
        //wait a few seconds to normalize the automation speed
        Thread.sleep(2500);

        // call the scroll by pixels method
        JavascriptExecutor jse = (JavascriptExecutor)driver;

        //Store the WebElement of view loan breakdown
        WebElement viewloan = driver.findElement(By.xpath("//*[@id='toggle_pie']"));
        // scroll by view loan breakdown to see the entire calculator section
        jse.executeScript("arguments[0].scrollIntoView(true);",viewloan);

        //scroll by Mortgage calculator text to go back to the top of the page
        WebElement mlCalText = driver.findElements(By.xpath("//*[text()='Mortgage Calculator']")).get(1);
        jse.executeScript("arguments[0].scrollIntoView(true);",mlCalText);

    }// end of main
}// end of class
