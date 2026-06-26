package project;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constants.Constant;
import io.github.bonigarcia.wdm.WebDriverManager;
import utility.ScreenshotUtility;

public class BaseClass {
	Properties pro;
	FileInputStream file;
	
	public WebDriver driver; //initialize WebDriver
	
	@BeforeMethod(alwaysRun=true)
	@Parameters("browsers")
public void initializeBrowser(String browsers) throws IOException {
		pro=new Properties();
 		file=new FileInputStream(Constant.CONFIGFILE);
 		pro.load(file);
		if(browsers.equalsIgnoreCase("chrome")) {
	driver = new ChromeDriver(); //select browser
		}
		else if(browsers.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if (browsers.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().clearResolutionCache().forceDownload().setup();
			driver =new EdgeDriver();
		}
	driver.get(pro.getProperty("url")); //launch Url
	driver.manage().window().maximize(); //Maximize Url window
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //implicit wait
}
	@AfterMethod(alwaysRun=true)
	public void closeBrowser(ITestResult itestresult) throws IOException{//ITestResult- it is an interface, which manages the life cycle of test cases
		if(itestresult.getStatus()==ITestResult.FAILURE) {//if loop for in case failure
			ScreenshotUtility screenshotutility = new ScreenshotUtility();//object creation for utility class
			screenshotutility.getScreenshot(driver, itestresult.getName());
		}
	}
}
 