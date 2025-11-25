package Reusable_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class Static_Methods {

    //Method to click on any element
    public static void ClickMethod(WebDriver driver, String xpath, String elementname) {
        //Define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
        } catch (Exception e) {
            System.out.println("Unable to click on element" + elementname + " " + e);
        }
    }// End of click method

    //Method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementName) {
        //Define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
        } catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
        }//End of try catch
    }// End onf click method by index

    //Method to send keys to any element
    public static void SendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName) {
        //Define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
        } catch (Exception e) {
            System.out.println("Unable to send keys on element" + elementName + " " + e);
        }
    }// End of send keys method

    // Method to return a value from any element using getText
    public static String GetTextMethod(WebDriver driver, String xpath, String elementName) {
        //Define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //Initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try {
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
        }//End of try catch
        return returnValue;
    }//End of get text method


    //Reusable method for chrome options with webdriver
    public static WebDriver GetDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized","incognito");
        WebDriver driver = new ChromeDriver(options);
        return driver;
    }//End of driver method


    //Reusable method to select by visible text
    public static void SelectByVisibleText (WebDriver driver, String xpath, String visibleText, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            Select Dropdown = new Select(element);
            Dropdown.selectByVisibleText(visibleText);

        } catch (Exception e) {
            System.out.println("Unable to select by visible text on element " + elementName + " " + e);
        }//End of try catch
    }// End of select by VisibleText method


    //Reusable method to switch to tabs
    public static void SwitchTabs (WebDriver driver, int tab) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            //Switch to the tab
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        } catch (Exception e) {
            System.out.println("Unable to switch to tab"  + e);
        }//End of try catch
    }//End of switch to tab by index method


    //Reusable method to scroll by element
    public static void ScrollByElement(WebDriver driver, String xpath, String elementName){
        //Define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            //Initialize JavascriptExecutor
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(By.xpath(xpath));
            jse.executeScript("arguments[0].scrollIntoView(true);",element);
        } catch (Exception e) {
            System.out.println("Unable to scroll by element " + elementName + " " + e);
        }//End of try catch
    }//End of scroll by element method


    public static void ClickByVisibleText(WebDriver driver, String text, String elementName) {
        try {
            WebElement element = driver.findElement(By.xpath("//*[text()='" + text + "']"));
            element.click();
        } catch (Exception e) {
            System.out.println("Unable to click element with visible text: "
                    + text + " - " + e);
        }//End of try catch
    }//End of click by visible text method

}//End of class
