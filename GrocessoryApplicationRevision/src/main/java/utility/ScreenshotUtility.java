package utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {
	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException{//failedTestCase-variable to store the method name of failed test case
		TakesScreenshot scrShot=(TakesScreenshot) driver;//driver control transferred to TakesScreenshot,and capture screenshot by calling
		File screenShot= scrShot.getScreenshotAs(OutputType.FILE);// to store the screenshot temporarily
		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date());//to get the time at which the screenshot captures
		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");//folder creation,user.dir-used to take the local path of the project,
		//system-class,getproperty is a method,//outputscreenshot-is the folder name created
		if(!f1.exists()) {//if folder is not created inside f1,using this method mkdirs,folder is created.
			f1.mkdirs();
		}
		//how to save the file
		String destination = System.getProperty("user.dir") + "//outputScreenshot//" + failedTestCase + timeStamp + ".png";//path to save the file
		File finalDestination = new File(destination);//new file creation to change the location of the screenshot.
		FileHandler.copy(screenShot, finalDestination);	//coping the file from screenShot to finalDestination.
	}
}
