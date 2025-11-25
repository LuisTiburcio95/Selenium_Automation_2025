package Day14_111825;

import Reusable_Methods.Annotation_Methods;
import Reusable_Methods.Static_Methods_Logger;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.remote.Browser;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class T1_Bing_ReusableAnnotations extends Annotation_Methods {

    @Test
    public void getCoPilotInfo() throws InterruptedException {
        //navigate to bing home
        driver.navigate().to("https://www.bing.com");
        Thread.sleep(2000);
        //click on copilot icon
        Static_Methods_Logger.ClickMethod(driver,"//*[@class='customIcon']","Copilot Icon",logger);
        //ArrayList to switch to the new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        String result = Static_Methods_Logger.GetTextMethod(driver,"//*[@class='text-xl']","Text Info",logger);
        System.out.println("CoPilot info: " + result);
        logger.log(LogStatus.INFO,"CoPilot info: " + result);
    }//end of test 1

    @Test(dependsOnMethods = "getCoPilotInfo")
    public void sendMessageAndVerify() {
        Static_Methods_Logger.SendKeysMethod(driver,"//*[@id='userInput']","Testing","Text Field",logger);
        Static_Methods_Logger.ClickMethod(driver,"//*[@data-testid='submit-button']","Send Button",logger);
        String message = Static_Methods_Logger.GetTextMethod(driver,"//*[@data-testid='date-divider']","Message Text",logger);
        System.out.println("Message info: " + message);
        logger.log(LogStatus.INFO,"Message info: " + message);
    }//end of test 2

}//End of class
