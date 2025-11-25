package Day10_110425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_Try_Catch {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //Navigate to mlcalc home page
        driver.navigate().to("https://www.mlcalc.com");
        Thread.sleep(2500);
        //Clear and enter new value on purchase price using try catch
        try {
            WebElement pPrice = driver.findElement(By.xpath(("//*[@name='ma']")));
            pPrice.clear();
            pPrice.sendKeys("450000");
        } catch (Exception e) {
            System.out.println("Unable to enter value on Purchase Price " + e);
        }//End of try catch

        //Clear and enter new value on down payment using try catch
        try {
            WebElement dPayment = driver.findElement(By.xpath("//*[@name='dp']"));
            dPayment.clear();
            dPayment.sendKeys("60000");
        } catch (Exception e) {
            System.out.println("Unable to enter value on Down Payment " + e);
        }//End of try catch

        //Clear and enter new value on interest rate using try catch
        try {
            WebElement intRate = driver.findElement(By.xpath("//*[@name='ir']"));
            intRate.clear();
            intRate.sendKeys("3");
        } catch (Exception e) {
            System.out.println("Unable to enter value on Interest Rate " + e);
        }//End of try catch

        //Click on calculate button using try catch
        try {
            driver.findElement(By.xpath("//*[@value='Calculate']")).click();
        } catch (Exception e) {
            System.out.println("Unable to click on Calculate button " + e);
        }//End of try catch

        Thread.sleep(2500);

        //Capture monthly payment amount using try catch
        try {
            String mntPayment = driver.findElements(By.xpath("//*[@style='font-size: 32px']")).get(0).getText();
            System.out.println("Monthly Payment is: " + mntPayment);
        } catch (Exception e) {
            System.out.println("Unable to capture monthly payment amount " + e);
        }//End of try catch

    }//End of main
}//End of class
