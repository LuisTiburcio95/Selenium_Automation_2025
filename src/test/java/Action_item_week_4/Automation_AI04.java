package Action_item_week_4;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.sql.Driver;
import java.util.ArrayList;

public class Automation_AI04 {
    public static void main(String[] args) throws InterruptedException {

        //Create a ArrayList to store 3 different zip codes
        ArrayList<String> zipcode = new ArrayList<>();
        zipcode.add("11218");
        zipcode.add("10036");
        zipcode.add("07030");
        //Initialize ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //Add maximize, incognito argurment to ChromeOptions
        options.addArguments("start-maximized", "incognito");
        //Define the WebDriver with ChromeOptions
        WebDriver driver = new ChromeDriver(options);
        //Create a for loop to iterate through the ArrayList
        for (String zip : zipcode) {
            //Navigate to weightwatchers home page
            driver.navigate().to("https://www.weightwatchers.com/us");
             //Wait a few seconds to normalize the automation speed
            Thread.sleep(2000);
            //Click on Find a Workshop on top right side of the page
            driver.findElements(By.xpath("//*[text()='Find a Workshop']")).get(0).click();
            //Click on in-person link
            //driver.findElement(By.xpath("//*[text()='In-Person']")).click();
            //Wait for 2 seconds to normalize the automation speed
            Thread.sleep(2000);
            //Store the locator as a WebElement to clear
            WebElement locator = driver.findElement(By.xpath("//*[@id='location-search']"));
            //Clear the field
            locator.clear();
            //Enter the zip code from the ArrayList
            locator.sendKeys(zip);
            //Click on the search arrow
            driver.findElement(By.xpath("//*[@id='location-search-cta']")).click();
            //Wait for 2 seconds
            Thread.sleep(2000);
            //Call the scroll by pixels method
            JavascriptExecutor jse = (JavascriptExecutor)driver;
            // scroll down 400 pixels
            jse.executeScript("scroll(0,400);");
            //Store the links as an ArrayList WebElement
            ArrayList<WebElement> links = new ArrayList<>(driver.findElements(By.xpath("//*[@class='wrapperLink-rmsRn']")));
            //Click on the first link
            links.get(0).click();
            //Capture the entire address on a variable and print the result
            String address = driver.findElements(By.xpath("//*[@class='infoContainer-SM1i_']")).get(0).getText();
            System.out.println(" The Address for " + zip + " is " + address);
            //Store the WebElement to scroll down to the in person table
            WebElement inperson = driver.findElement(By.xpath("//*[contains(@class,'title-UbUc9')]"));
            //Scroll down to in person table
            jse.executeScript("arguments[0].scrollIntoView(true);",inperson);
            //Wait for 2 seconds
            Thread.sleep(2000);
            //Using contains capture the entire table with days and hours for in person
            driver.findElement(By.xpath("//*[contains(text(),'Upcoming In-Person Workshops')]"));
            //Store the in person table into a string variable and print the result
            String table = driver.findElement(By.xpath("//*[@class='scheduleContainerMobile-ps6Rm']")).getText();
            //System.out.println(" The Schedule for in person " + " is " + table);
            System.out.println("---Upcoming In-Person Workshops---");
            System.out.println(table.replaceAll("-", "-"));

        }// end of for loop
    }// end of main
}// end of class
