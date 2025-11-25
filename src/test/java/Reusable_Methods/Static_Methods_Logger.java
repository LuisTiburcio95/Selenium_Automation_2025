package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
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

public class Static_Methods_Logger {

    //Method to click on any element
    public static void ClickMethod(WebDriver driver, String xpath, String elementname, ExtentTest status) {
        //Define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
            status.log(LogStatus.PASS,"Successfully clicked on " + elementname);
        } catch (Exception e) {
            System.out.println("Unable to click on element" + elementname + " " + e);
            status.log(LogStatus.FAIL,"Unable to click on " + elementname + " " + e);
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
    public static void SendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName, ExtentTest status) {
        //Define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        status.log(LogStatus.PASS,"Successfully sent keys on " + elementName);
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            element.clear();
            element.sendKeys(userValue);
        } catch (Exception e) {
            System.out.println("Unable to send keys on element" + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to send keys on element " + elementName + " " + e);
        }//End of try catch
    }// End of send keys method

    // Method to return a value from any element using getText
    public static String GetTextMethod(WebDriver driver, String xpath, String elementName, ExtentTest status) {
        //Define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        status.log(LogStatus.PASS,"Successfully Captured text on  " + elementName);
        //Initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try {
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to get text on element " + elementName + " " + e);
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


    //method to submit on any element
    public static void submitMethod(WebDriver driver, String xpath, String elementName, ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).submit();
            status.log(LogStatus.PASS,"Successfully submit on " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to submit on element " + elementName + " " + e);
        }//End of try catch
    }//end of submit method

    //method to capture title of the page
    public static String captureTitle(WebDriver driver, String elementName, ExtentTest status) {
        String title = "";
        try {
            title = driver.getTitle();
            System.out.println("Successfully captured title: " + title);
            status.log(LogStatus.PASS, "Successfully captured title: " + title);
        } catch (Exception e) {
            System.out.println("Unable to capture title for element: " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to capture title for element: " + elementName + " | Exception: " + e);
        }//end of try catch
        return title;
    }//end of captureTitle

    public static void ScrollByPixelsMethod(WebDriver driver, int pixels, ExtentTest logger) {
        try {
            ((JavascriptExecutor) driver).executeScript("scroll(0," + pixels + ");");
            logger.log(LogStatus.PASS, "Successfully scrolled by " + pixels + " pixels");
        } catch (Exception e) {
            System.out.println("Unable to scroll by " + pixels + " pixels: " + e);
            logger.log(LogStatus.FAIL, "Unable to scroll by " + pixels + " pixels: " + e);
        }
    }

}//End of class
