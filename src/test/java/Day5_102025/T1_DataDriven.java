package Day5_102025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

import static org.openqa.selenium.By.xpath;

public class T1_DataDriven {
    public static void main(String[] args) throws InterruptedException {

        // initialize ArrayList for sports

        ArrayList<String> sports = new ArrayList<>();
        sports.add("Soccer");
        sports.add("Basketball");
        sports.add("Baseball");
        sports.add("Tennis");
        sports.add("Cricket");

        //define the web driver here. Note: don't place it inside the for loop
        WebDriver Driver = new ChromeDriver();

        // create a for loop to iterate through the sports ArrayList
        for (int i = 0; i < sports.size(); i++) {

         // navigate to bing website

            Driver.navigate().to("https://www.bing.com");
            Driver.manage().window().maximize(); // optional
            // enter a keyword from the sports ArrayList on the search field
            Driver.findElement(By.xpath("//*[@name='q']")).sendKeys(sports.get(i));
            //submit on the search field
            Driver.findElement(By.xpath("//*[@name='q']")).submit();
            // wait for 2 seconds
            //Thread.sleep(2000);
            // capture and store the search results
            //String results = Driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();
            // print the search results
            //System.out.println("Result for " + sports.get(i) + " is: " + results);

        }// end of loop
    }// end of main
}// end of class
