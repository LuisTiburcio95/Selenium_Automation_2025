package Day7_102725;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_WebElement_Mlcalc {

    public static void main(String[] args) throws InterruptedException {


        // set up chromeoptions to maximized and incognito
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        WebDriver driver = new ChromeDriver(options);
        // navigated to mlcalc home page
        driver.navigate(). to("http://www.mlcalc.com");
        // wait a few seconds to normalize the automation speed
        Thread.sleep(3000);
        // clear and then enter a new Purchase Price
        WebElement pPrice = driver.findElement(By.xpath("//*[@id='ma']"));
        // clear the field
        pPrice.clear();
        // Type your new purchase price
        pPrice.sendKeys("400000");


    }// end of main
}// end of class
