
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Functions.Element.ClickByXpath;
import static Reports.AllureReport.SaveTextLog;
import static Reports.AllureReport.Screenshots;


@Listeners({io.qameta.allure.testng.AllureTestNg.class})

public class widgets extends Base{



     @Test(priority = 0,enabled = true)
    public void Accordain() throws InterruptedException {
        open_website();
        ClickByXpath(driver,"//*[@href=\"Widgets.html\"]");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@href=\"Accordion.html\"]");
        Thread.sleep(2000);
        WebElement Collapsible_1= driver.findElement(By.xpath("//*[@href=\"#collapse1\"]//b[1]"));
        System.out.println(Collapsible_1.getText());
        WebElement Collapsible_1_des= driver.findElement(By.xpath("//*[@id=\"collapse1\"]//div[@class=\"panel-body\"]"));
         System.out.println(Collapsible_1_des.getText());
         ClickByXpath(driver,"//*[@href=\"#collapse2\"]");
         Thread.sleep(1000);
         WebElement Collapsible_2= driver.findElement(By.xpath("//*[@href=\"#collapse2\"]//b[1]"));
         System.out.println(Collapsible_2.getText());
         SaveTextLog("Collapsible_2");
         Screenshots(driver,"Collapsible_2");





    }
}
