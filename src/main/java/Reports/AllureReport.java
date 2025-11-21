package Reports;

import io.qameta.allure.Allure;
import io.qameta.allure.AllureLifecycle;
import io.qameta.allure.Attachment;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class AllureReport {


    public void deletePrevoiusReport() throws IOException {
       try {
           String filepath=System.getProperty("user.dir")+"\\allure-results";
           File file=new File(filepath);
           FileUtils.deleteDirectory(file);
           System.out.println("previous report deleted");

       }
        catch (Exception e){
            System.out.println("Error ---"+e.getMessage());
            throw e;
        }
    }

    public static void changeStepName(String name)
    {
        AllureLifecycle lifecycle = Allure.getLifecycle();
        lifecycle.updateStep(testStep -> testStep.setName(name));
    }

     @Attachment(value = "{message}",type = "image/png")
    public static byte[] Screenshots(WebDriver driver,String message){
        return ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value = "{0}",type = "text/plain")
    public static String SaveTextLog(String message){
        System.out.println(message);
        return message;
    }
}
