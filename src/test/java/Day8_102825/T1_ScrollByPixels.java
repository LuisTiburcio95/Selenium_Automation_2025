package Day8_102825;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_ScrollByPixels {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window(). maximize();
        //navigate to bing home page
        driver.navigate().to("http://www.mortgagecalculator.org");
        //wait a few seconds to normalize the automation speed
        Thread.sleep(2500);

        // call the scroll by pixels method
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        // scroll toward the bottom of the page by 400 pixels
        jse.executeScript("scroll(0,400);");

        Thread.sleep(2500); // this to pause for you view and we will scroll back up 400 pixels
        jse.executeScript("scroll(0,-400);");


    }// end of main
}// end of class
