package Day4_101425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_getText {

    public static void main(String[] args) throws InterruptedException {

        //initialize and define the WebDriver
        WebDriver driver = new ChromeDriver();

        //navigate to bing website
        driver.navigate().to("https://www.bing.com");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        //enter a keyword let say basketball on the search field
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("basketball");

        //click on search icon
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@name='q']")).submit();
        Thread.sleep(2000);

        //capture the search results and print it
        String results = driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();
        System.out.println("Result is: " + results);

         // print only the search number from the results
        String[] arrayMessage = results.split(" ");
        System.out.println("Search Number is " + arrayMessage[1]);

        //quit the session
        driver.quit();

    }//end of main
}// end of class
