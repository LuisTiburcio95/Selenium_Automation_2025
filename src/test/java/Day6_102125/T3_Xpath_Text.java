package Day6_102125;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T3_Xpath_Text {

    public static void main(String[] args) throws InterruptedException {

        //ChromeOptions is a command in selenium that utilizes some preconditions for your Chrome browser/driver

        //initialize ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add maximize argurment to ChromeOptions
        options.addArguments("start-maximized");
        //add incognito argument to ChromeOptions
        options.addArguments("incognito");
        //add headless argument to ChromeOptions
        //options.addArguments("headless");

        // define the WebDriver with ChromeOptions
        WebDriver driver = new ChromeDriver(options);

        //Navigate to uhc home page
        System.out.println("Navigating to bing home page");
        driver.navigate().to("https://www.uhc.com");

        Thread.sleep(3000);

        //Click on Shop insurance
        driver.findElement(By.xpath("//*[text()='Shop insurance']")).click();
        //click on Health insurance plan link
        //Thread.sleep(3000);
        //driver.findElement(By.xpath("//*[text()='Health insurance plans']")).click();

    }// end of main

}// end of class
