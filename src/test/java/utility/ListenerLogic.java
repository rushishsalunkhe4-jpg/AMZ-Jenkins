package utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerLogic implements ITestListener 
{

    public static WebDriver driver;   //Global variable 
	public void onTestSuccess(ITestResult result) {
	
		ITestListener.super.onTestSuccess(result);
		TakesScreenshot tS= (TakesScreenshot) driver;
	    File source=tS.getScreenshotAs(OutputType.FILE);
	    File destination=new File("C:\\Users\\Rushikesh\\eclipse-workspace\\AutomationE2E\\test-output\\Scrrenshot\\pass\\TestCase"+result.getName()+".png");
	    try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
	}


	public void onTestFailure(ITestResult result) {
		
		ITestListener.super.onTestFailure(result);
		TakesScreenshot tS= (TakesScreenshot) driver;
	    File source=tS.getScreenshotAs(OutputType.FILE);
	    File destination=new File("C:\\Users\\Rushikesh\\eclipse-workspace\\AutomationE2E\\test-output\\Scrrenshot\\Fail\\TestCase"+result.getName()+"png");
	    try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}




}
