package Action_item_week_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class Automation_AI03 {

    public static void main(String[] args) throws InterruptedException {

        //Create a ArrayList to store 3 different doctors
        ArrayList<String> doctors = new ArrayList<>();
        doctors.add("Neurology");
        doctors.add("Chiropractor");
        doctors.add("Dermatology");

        //Initialize ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //Add maximize argurment to ChromeOptions
        options.addArguments("start-maximized");
        //Add incognito argument to ChromeOptions
        options.addArguments("incognito");
        //Add headless argument to ChromeOptions
        //options.addArguments("headless");

        // Define the WebDriver with ChromeOptions
        WebDriver driver = new ChromeDriver(options);

        //Create a for loop to iterate through the ArrayList
        for (String doctor : doctors) {

            //Navigate to webmd home page
            driver.navigate().to("https://www.webmd.com");
            //System.out.println("Navigating to WebMD home page");
            //Capture the title of the page

            Thread.sleep(2000);

            String actualTitle = driver.getTitle();
            if (actualTitle.equals("WebMD - Better information. Better health.")) {
                System.out.println("Title matches as expected");
            } else {
                System.out.println("Title doesn't match. Actual title is: " + actualTitle);

            }//End of else

            //Click on Find a Doctor
            driver.findElement(By.xpath("//*[text()='Find a Doctor']")).click();
            //Wait for 3 seconds
            Thread.sleep(3000);
            //A dropdown appears when you click on Find a Doctor, so we will click on View All directly
            //driver.findElement(By.xpath("//*[text()=' View All ']")).click();
            //Enter a value for doctor from the ArrayList
           driver.findElement(By.xpath("//*[@id='searchkeywords_desktop']")).sendKeys(doctor);
            //Click on the search button
           driver.findElement(By.xpath("//*[text()='Search']")).click();
            //Wait for 5 seconds
           Thread.sleep(5000);
            //Capture the search result and store it in a string variable
            String result = driver.findElement(By.xpath("//*[@class='count-txt']")).getText();
            // Split the result and print out only the search number
           String[] arrayListResult = result.split(" ");
            System.out.println("The search number for " + doctor + " is " + arrayListResult[0]);

        }//End of for loop
        //Quit the driver
        driver.quit();

    }//End of main
}// End of class

