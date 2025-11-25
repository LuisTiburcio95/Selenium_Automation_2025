package Day7_102725;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T3_Contains {

    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window(). maximize();
        //navigate to bing home page
        driver.navigate().to("http://bing.com");
        //wait a few seconds to normalize the automation speed
        Thread.sleep(3000);

        // using contains, click on copilot link
        driver.findElements(By.xpath("//*[contains(@class,'scope')]")).get(2).click();

    }// end of main
}// end of class
