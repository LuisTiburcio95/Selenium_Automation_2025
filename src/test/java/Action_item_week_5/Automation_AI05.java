package Action_item_week_5;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class Automation_AI05 {
    public static void main(String[] args) throws InterruptedException {

        //Create a ArrayList for multiple zipcode values
        ArrayList<String> zipcode = new ArrayList<>();
        zipcode.add("07305");
        zipcode.add("07305");
        //Create a ArrayList for multiple Policy Start dates
        ArrayList<String> policyStartDate = new ArrayList<>();
        policyStartDate.add("12/01/2025");
        policyStartDate.add("12/15/2025");
        //Create a ArrayList for multiple First Names
        ArrayList<String> firstName = new ArrayList<>();
        firstName.add("Joseph");
        firstName.add("Jane");
        //Create a ArrayList for multiple last Names
        ArrayList<String> lastName = new ArrayList<>();
        lastName.add("Doe");
        lastName.add("Smith");
        //Create a ArrayList for multiple street Address
        ArrayList<String> streetAddress = new ArrayList<>();
        streetAddress.add("112 lembeck ave,jersey city, nj");
        streetAddress.add("171 ocean ave, jersey city, nj");
        //Create a ArrayList for multiple DOB dates
        ArrayList<String> dob = new ArrayList<>();
        dob.add("01/01/1990");
        dob.add("02/02/1992");
        //Create a ArrayList for multiples home build years
        ArrayList <String> BuildYear = new ArrayList<>();
        BuildYear.add("1990");
        BuildYear.add("2000");
        //Create a ArrayList for date of purchase current home
        ArrayList<String> Pdate = new ArrayList<>();
        Pdate.add("11/2000");
        Pdate.add("12/2000");

        //Define the WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        for (int i = 0; i < zipcode.size(); i++) {

            //Navigate to Geico website
            driver.navigate().to("https://www.geico.com");
            //Wait a few seconds to normalize the automation speed
            Thread.sleep(2000);
            //Select the homeowners option Use Try and Catch Exception for xpath debugging
            try {
                driver.findElements(By.xpath("//*[@data-product='homeowners']")).get(0).click();
            } catch (Exception e) {
                System.out.println("Unable to select homeowners" + e);
            }//End of try catch

            //Enter Zipcode from ArrayList using try and catch
            try {
                WebElement zipCodeSearch = driver.findElement(By.xpath("//*[@id='zip']"));
                zipCodeSearch.clear();
                zipCodeSearch.sendKeys(zipcode.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter Zipcode" + e);
            }//End of try catch

            //Click on start a Quote after entering values using try and catch
            try {
                driver.findElement(By.xpath("//*[@class='submitButton btn btn--primary btn--full-mobile']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Start a Quote" + e);
            }//End of try catch

            //Add some sleep statement
            Thread.sleep(2500);

            //Type first name from the ArrayList
            try {
                driver.findElement(By.xpath("//*[@aria-label='First Name']")).sendKeys(firstName.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter first name" + e);
            }//End of try catch

            //Type last name from the ArrayList
            try {
                driver.findElement(By.xpath("//*[@aria-label='Last Name']")).sendKeys(lastName.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter last name" + e);
            }//End of try catch

            //Enter DOB from the ArrayList
            try {
                driver.findElement(By.xpath("//*[@aria-label='Date of Birth']")).sendKeys(dob.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter DOB" + e);
            }//End of try catch

            //Call the scroll by pixels method
            JavascriptExecutor jse = (JavascriptExecutor)driver;
            // scroll down 400 pixels
            jse.executeScript("scroll(0,200);");

            //Click on next
            try {
                driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on next" + e);
            }//End of try catch

            //Add some sleep statement
            Thread.sleep(2500);

            //Enter the street address from the ArrayList
            try {
                driver.findElement(By.xpath("//*[@type='search']")).sendKeys(streetAddress.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter street address" + e);
            }//End of try catch

            //Click on next
            try {
            driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
            System.out.println("Unable to click on next" + e);
            }//End of try catch

            Thread.sleep(2500);

            //Verify the address by clicking on first option
            try {
            driver.findElement(By.xpath("//*[@id='Id_bca10689930549f98117204a7341ef0e0']")).click();
            } catch (Exception e) {
            System.out.println("Unable to verify address " + e);
            }//End of catch

            //Click on next
            try {
                driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
              System.out.println("Unable to click on next" + e);
           }//End of try catch

            Thread.sleep(2500);

            //Select no because we are not but a new home
           try {
               driver.findElement(By.xpath("//*[@id='Id_YesNoIsPurchasingHome_501371']")).click();
           } catch (Exception e) {
               System.out.println("Unable to select no" + e);
           }//End of try catch

            //Select no because we have lived in the house for more than 2 years
            try {
                driver.findElement(By.xpath("//*[@id='Id_HasMovedRecentlyCollect_232341']")).click();
            } catch (Exception e) {
                System.out.println("Unable to select no" + e);
            }//End of try catch

            //Click on next
            try {driver.findElement(By.xpath("//*[@type='submit']")).click();
          } catch (Exception e) {
                System.out.println("Unable to click on next" + e);
           }//End of try catch

            //Enter a policy start date
            try {
            WebElement stardate = driver.findElement(By.xpath("//*[@placeholder='MM/DD/YYYY']"));
            stardate.click();
            stardate.clear();
            stardate.sendKeys(policyStartDate.get(i));
            } catch (Exception e) {
            System.out.println("Unable to enter policy start date" + e);
            }//End of try catch

            //Click on next
            try {
            driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
            System.out.println("Unable to click on next " + e);
            }//End of catch

            //Select yes from the dropdown
            WebElement currenthome = driver.findElement(By.xpath("//*[@id='Id_GiveCurrentPropertyInsuranceType_13463']"));
            Select dropDown = new Select(currenthome);
            //Select by visible text
            dropDown.selectByVisibleText("yes");

            //Enter the year your home was build
            try {
                driver.findElement(By.xpath("//*[@id='Id_GiveHomeBuiltYear_65040']")).sendKeys(BuildYear.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter Year Build" + e);
            }//End of try catch

            //Enter the date of purchase current home
            try {
                driver.findElement(By.xpath("//*[@id='Id_GiveHomePurchaseDate_99384']")).sendKeys(Pdate.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter date of purchase" + e);
            }//End of try catch

            //Click on next
            try {
                driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on next " + e);
            }//End of catch

            //Select yes because the home is within 1000 feet of a fire hydrant
            try {
                driver.findElement(By.xpath("//*[@value='Yes']")).click();
            } catch (Exception e) {
                System.out.println("Unable to select no" + e);
            }//End of try catch

            //Click on next
            try {
                driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on next " + e);
            }//End of catch

            //Select brick/stone from the options
            try {
                driver.findElement(By.xpath("//*[@id='labelForBrickStone']")).click();
            } catch (Exception e) {
                System.out.println("Unable to select no" + e);
            }//End of try catch

            //Select brick stonemasonry from the dropdown
            WebElement constm = driver.findElement(By.xpath("//*[@id='Id_GiveConstructionTypeValue_51146']"));
            Select drop = new Select(constm);
            //Select by visible text
            dropDown.selectByVisibleText("Brick Stone Masonry ");

            //Click on next
            try {
                driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on next " + e);
            }//End of catch

            //Select gable from roof shape the options
            try {
                driver.findElement(By.xpath("//*[@id='Id_GiveRoofShape_23958-Gable']")).click();
            } catch (Exception e) {
                System.out.println("Unable to select gable from roof shape" + e);
            }//End of try catch

            //Click on next
            try {
                driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on next " + e);
            }//End of catch


        }//End of for loop
    }//End of main
}//End of class
