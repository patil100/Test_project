import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import java.awt.*;
import java.util.Set;

import static Functions.Element.ClickByXpath;

public class Window_script extends Base{

@Test
    public void verify_WindowsNewTab() throws InterruptedException {
        open_website();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500);");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@class=\"nav navbar-nav\"]//li[4]//a[@href=\"SwitchTo.html\"]");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@href=\"Windows.html\"]");
        Thread.sleep(1000);
      String parent_window= driver.getWindowHandle();
        System.out.println("patrent windows------"+parent_window);
        String parent_title=driver.getTitle();
        System.out.println("parent window title-------------"+parent_title);
        ClickByXpath(driver,"//*[@href=\"http://www.selenium.dev\"]");

        Set<String> window=driver.getWindowHandles();
    System.out.println("windows-------------"+window);

    String expectedTitle="Selenium";
        for (String child:window){
            driver.switchTo().window(child);
            String child_title=driver.getTitle();
            System.out.println("Switched to window: " + child + " | Title: " + child_title);

            if (child_title.contains(expectedTitle)) {
                System.out.println("Found expected window: " + child_title);
                break;
            }
        }
          driver.switchTo().window(parent_window);

        String returnWtitle=driver.getTitle();
    System.out.println("Return parent winows title "+returnWtitle);

    if (returnWtitle.equals(parent_title)){
        System.out.println("window return to parent windows");
    }else {
        System.out.println("windows on child ");
    }

    }

@Test
    public void separteWindow() throws InterruptedException {
        open_website();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500);");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@class=\"nav navbar-nav\"]//li[4]//a[@href=\"SwitchTo.html\"]");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@href=\"Windows.html\"]");
        Thread.sleep(1000);
        ClickByXpath(driver,"//*[@href=\"#Seperate\"]");
        Thread.sleep(1000);
        String parent_window= driver.getWindowHandle();
        System.out.println("patrent windows------"+parent_window);
        String parent_title=driver.getTitle();
        System.out.println("parent window title-------------"+parent_title);
        ClickByXpath(driver,"//*[@id=\"Seperate\"]/button");

        Set<String> window=driver.getWindowHandles();
        System.out.println("windows-------------"+window);

        String expectedTitle="Selenium";
        for (String child:window){
            driver.switchTo().window(child);
            String child_title=driver.getTitle();
            System.out.println("Switched to window: " + child + " | Title: " + child_title);

            if (child_title.contains(expectedTitle)) {
                System.out.println("Found expected window: " + child_title);
                break;
            }
        }
        driver.switchTo().window(parent_window);

        String returnWtitle=driver.getTitle();
        System.out.println("Return parent winows title "+returnWtitle);

        if (returnWtitle.equals(parent_title)){
            System.out.println("window return to parent windows");
        }else {
            System.out.println("windows on child ");
        }

    }

}
