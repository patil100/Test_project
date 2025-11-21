import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import static Functions.Element.ClickByXpath;
import static Functions.Alerts.AccptedAlert;

public class Alert_script extends Base{



    @Test(priority = 0)
    public  void Alert() throws InterruptedException {
        open_website();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500);");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@class=\"nav navbar-nav\"]//li[4]//a[@href=\"SwitchTo.html\"]");
        Thread.sleep(2000);
        ClickByXpath(driver,"//a[@href=\"Alerts.html\"]");
        Thread.sleep(2000);
        ClickByXpath(driver,"//*[@onclick=\"alertbox()\"]");
        Thread.sleep(2000);
        AccptedAlert(driver);





    }




}
