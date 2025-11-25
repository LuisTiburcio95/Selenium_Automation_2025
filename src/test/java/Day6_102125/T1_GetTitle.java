package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;

public class T1_GetTitle {

    public static void main(String[] args) {

         //initial the WebDriver

         WebDriver driver = new ChromeDriver();

         //navigate to google home page
         driver.navigate().to("https://www.google.com");
         //maximize the driver
         driver.manage().window().maximize();
         //capture the title of the page
         String actualTitle = driver.getTitle();
         //System.out.println("Actual title is: " + actualTitle);
         //verify the actual title matches the expected Google
        if (actualTitle.equals("Google")) {
            System.out.println("Title matches as expected");
        } else {
            System.out.println("Title doesn't match. Actual title is: " + actualTitle);


        }// end of else
    }// end of main
}// end of class
