import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import static Functions.Element.ClickByXpath;
import static Functions.Element.SendKeyByXpath;

public class frame_Script extends Base{


   @Test
    public void singleFrame() throws InterruptedException {
        open_website();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500);");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@class=\"nav navbar-nav\"]//li[4]//a[@href=\"SwitchTo.html\"]");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@href=\"Frames.html\"]");
        Thread.sleep(3000);
    WebElement iframe= driver.findElement(By.xpath("//*[@name=\"SingleFrame\"]"));
    driver.switchTo().frame(iframe);
          SendKeyByXpath(driver,"swapnil","//*[@type=\"text\"]");
    }

    @Test
    public void Multiframe() throws InterruptedException {
        open_website();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500);");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@class=\"nav navbar-nav\"]//li[4]//a[@href=\"SwitchTo.html\"]");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@href=\"Frames.html\"]");
        Thread.sleep(3000);
        js.executeScript("window.scrollBy(0,500);");
        ClickByXpath(driver,"//*[@href=\"#Multiple\"]");
        Thread.sleep(2000);
        WebElement first_frame= driver.findElement(By.xpath("//*[@src=\"MultipleFrames.html\"]"));
        driver.switchTo().frame(first_frame);
        WebElement second_frame= driver.findElement(By.xpath("//*[@class=\"iframe-container\"]//iframe[@src=\"SingleFrame.html\"]"));
        driver.switchTo().frame(second_frame);
        SendKeyByXpath(driver,"12345","//*[@type=\"text\"]");
   }
}
