package Action_item_week_6;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.ArrayList;

import static Reusable_Methods.Static_Methods.*;

public class Assigment6_Test {


    public class Assignment6_Test {


        //declare the global variables outside the methods so that it can be reusable with other annotation methods
        WebDriver driver;
        //declare the arraylist variable
        ArrayList<String> policyTypes = new ArrayList<>();

        @BeforeSuite
        //call method to set up driver from static methods class
        public void setUpDriver(){
            driver = GetDriver();
        }//end of before suite

        @AfterSuite
        public void quitDriver(){
            driver.quit();
        }//end of after suite

        @Test(priority = 1)

        public void TC1_GeicoLoginTest(){

            //add values to array list
            policyTypes.add("Snowmobile");
            policyTypes.add("Motorcycle");
            policyTypes.add("Homeowners");

            //create a for loop to select policy types to log in

            for (int i = 0; i < policyTypes.size(); i++) {

                driver.navigate().to("https://www.geico.com");

                // click on login button
                ClickMethod(driver, "//*[text()='Log In']", "loginButton");

                //select the policy type from login dropdown by visible text
                SelectByVisibleText(driver, "//*[@id='manage_select']", policyTypes.get(i), "policyTypeDropdown");

                //click on login button
                ClickMethod(driver, "//*[@id='manageSubmit']", "loginButton");

                System.out.println("Successfully attempted to login with policy type: " + policyTypes.get(i));

            }//End of for loop
        }//End of test1

        @Test(priority = 2)

        public void TC2_fidelisCareSwitchTabs() throws InterruptedException {
            //Navigate to fideliscare homepage
            driver.navigate().to("https://www.fideliscare.org");

            //Click on shop for a plan
            ClickMethod(driver, "//*[text()='Shop For a Plan']", "shopButton");

            //Click on the first shop
            ClickMethod(driver,"//*[text()='Shop for a Plan']","firstShop");

            //Scroll to the search link for medical professionals using scroll by element method
            ScrollByElement(driver,"//*[contains(text(),'Search for a medical professional')]","searchLink");

            //Click on search link
            ClickMethod(driver,"//*[@href='/Find-A-Doctor']","searchLink");

            //Switch to new tab that opens
            SwitchTabs(driver, 1);

            //Wait 2 seconds
            Thread.sleep(2000);

        }//End of test2

    }//End of inner class

}//End of outer class
