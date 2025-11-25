package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class T2_Dropdown_Xpath {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //Loop through list of months using ArrayList by passing the list values in your xpath text
        ArrayList<String> monthslist = new ArrayList<>();
        monthslist.add("Jan");
        monthslist.add("Feb");
        monthslist.add("Mar");
        monthslist.add("Apr");
        monthslist.add("May");

        //Interate through the monthslist ArrayList with a for loop
        for (int i = 0; i < monthslist.size(); i++) {
            // Navigate to Mortgage Calculator website
            driver.navigate().to("https://www.mortgagecalculator.org");
            // Wait a few seconds to normalize the automation speed
            Thread.sleep(2500);
            //Select december from the start month dropdown
            driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
            driver.findElement(By.xpath("//*[text()='"+monthslist.get(i)+"']")).click();
            //Add a wait time to see the selected month
            Thread.sleep(2500);

            //Quit the driver
            //driver.quit();

        }// end of for loop

    }// end of main

}// end of class
