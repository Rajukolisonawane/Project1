package utility;


import java.io.File;
import java.io.IOException;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListnerLogic  implements ITestListener
{
    public static WebDriver driver;

    @Override
    public void onTestSuccess(ITestResult result) 
    {
            ITestListener.super.onTestSuccess(result);
            Reporter.log("Test Case is Pass");
            TakesScreenshot ts=        (TakesScreenshot) driver;
            File source=        ts.getScreenshotAs(OutputType.FILE);
            File destination=new File("D:\\Selenium Workspace\\test\\project1\\test-output\\screenshot\\Pass\\"+"PassTestCase"+Math.random()+".png");
           
            try {
                    FileHandler.copy(source, destination);
            } catch (IOException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
            }
    
    }

    @Override
    public void onTestFailure(ITestResult result) {
            // TODO Auto-generated method stub
            ITestListener.super.onTestFailure(result);
            Reporter.log("Test Case is Fail");
            TakesScreenshot ts=        (TakesScreenshot) driver;
            File source=        ts.getScreenshotAs(OutputType.FILE);
            File destination=new File("D:\\Selenium Workspace\\test\\project1\\test-output\\screenshot\\Fail\\"+"FailTestCase"+Math.random()+".png");
            try {
                    FileHandler.copy(source, destination);
            } catch (IOException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
            }
    }
    
     

}
