package Functions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class Driver {

     public static WebDriver driver;
    public static WebDriver driverallocation(String browserName){

        if (browserName.toLowerCase().contains("chrome")){
            WebDriverManager.chromedriver().setup();
             driver=new ChromeDriver();
            System.out.println("chrome browser iniatated  ");

        } else if (browserName.toLowerCase().contains("firefox")) {
            WebDriverManager.firefoxdriver().setup();
             driver=new FirefoxDriver();
            System.out.println("firefox browser iniatated  ");

        } else if (browserName.toLowerCase().contains("edge")) {
            WebDriverManager.edgedriver().setup();
             driver=new EdgeDriver();
            System.out.println("edge browser iniatated  ");

        }
        else {
            System.out.println("browser not found ");
        }
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
        return driver;

    }
}
