package Action_item_week_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

    public static void main(String[] args) throws InterruptedException {

        //initialize and define the WebDriver
        WebDriver driver = new ChromeDriver();

        //navigate to search brave website
        driver.navigate().to("https://search.brave.com");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        //enter a keyword let say amount of people in the United States 2024 on the search field
        driver.findElement(By.xpath("//*[@id='searchbox']")).sendKeys("amount of people in the united states 2024");

        //click on search icon
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id='submit-button']")).submit();
        Thread.sleep(2000);

        //capture the search results and print it
        String results = driver.findElement(By.xpath("//*[@class='wrapper-desktop']")).getText();
        System.out.println("Result is: " + results);

        // print only the search number from the results
        String[] arrayMessage = results.split(" ");
        System.out.println("Search Number is " + arrayMessage[1]);

        //quit the session
        driver.quit();

    }// end of main
}// end of class
