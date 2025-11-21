package Functions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Element {




    public  static void ClickByXpath(WebDriver driver,String xpath){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(80));
        WebElement element=wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        element.click();
    }
    public  static void ClickById(WebDriver driver,String Id){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(80));
        WebElement element=wait.until(ExpectedConditions.elementToBeClickable(By.id(Id)));
        element.click();
    }

    public static void SendKeyByXpath(WebDriver driver,String Keys,String xpath){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(60));
        WebElement element=wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        element.sendKeys(Keys);
    }

}
