package Functions;

import org.openqa.selenium.WebDriver;

public class Alerts {


    public static void AccptedAlert(WebDriver driver){
        driver.switchTo().alert().accept();
        System.out.println("Alert Accpeted ");
    }

    public static void DismissAlert(WebDriver driver){
        driver.switchTo().alert().dismiss();
        System.out.println("Alert dismissed ");
    }

    public static void getTextAlert(WebDriver driver){
        String text=driver.switchTo().alert().getText();
        System.out.println("Alert text------- "+text);
    }

    public static void SendkeysAlert(WebDriver driver,String keys){
       driver.switchTo().alert().sendKeys(keys);
        System.out.println(" SendkeysAlert" +keys);
    }

}
