package Action_item_week_6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static Reusable_Methods.Static_Methods.*;

public class SwitchTab_Test {
    public static void main(String[] args) throws InterruptedException {


        //Set up web driver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        WebDriver driver = new ChromeDriver();

        driver.navigate().to("https://www.fideliscare.org");

        Thread.sleep(2000);

        //click on shop for a plan
        ClickMethod(driver, "//*[text()='Shop For a Plan']", "shopButton");

        Thread.sleep(2000);

        //click on the first shop
        ClickMethod(driver,"//*[text()='Shop for a Plan']","firstShop");

        Thread.sleep(2000);

        //scroll to the search link for medical professionals using scroll by element method
        ScrollByElement(driver,"//*[contains(text(),'Search for a medical professional')]","searchLink");

        //click on search link
        ClickMethod(driver,"//*[@href='/Find-A-Doctor']","searchLink");

        //switch to new tab
        SwitchTabs(driver, 1);

    }//End of main
}//End of class
