package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class T1_Select_Statement {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        // Navigate to Mortgage Calculator website
        driver.navigate().to("https://www.mortgagecalculator.org");

        // Wait a few seconds to normalize the automation speed
        Thread.sleep(2500);

        //Select december from the start month dropdown
        WebElement starMonth = driver.findElement(By.xpath("//*[contains(@name,'start_month')]"));
        Select dropDown = new Select(starMonth);
        //Select by visible text
        dropDown.selectByVisibleText("Dec");
        //Select by index
        //dropDown.selectByIndex(11);
        //Select by value
        //dropDown.selectByValue("12");

        //Quit the driver
        driver.quit();

    }// end of main
}// end of class
