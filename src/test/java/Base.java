

import Functions.Driver;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import java.time.Duration;

import static Reports.AllureReport.SaveTextLog;
import static Reports.AllureReport.Screenshots;

public class Base {
 public WebDriver driver;
public WebDriverWait wait;


@BeforeClass
    public void DriverInvocation(){
        String browser=System.getProperty("browserproperty","chrome");
      driver= Driver.driverallocation(browser);
      wait=new WebDriverWait(driver, Duration.ofSeconds(80));
      SaveTextLog("Lunching Chrome browser");
    }
@Step
public void open_website(){
    driver.get("https://demo.automationtesting.in/WebTable.html");
    SaveTextLog("Open Demo website");
    Screenshots(driver,"open deno website");

}



@AfterClass
public void teardown(){
    driver.quit();
    SaveTextLog("Browser Closed");

}



}
