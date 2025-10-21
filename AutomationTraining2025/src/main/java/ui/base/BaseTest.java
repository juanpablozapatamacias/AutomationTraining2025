package ui.base;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.CapabilityType;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ui.utilities.CommonUtilities;
import ui.utilities.Log;

import ui.driver.WebDriverImpl;

public class BaseTest {

	protected String projectPath = System.getProperty("user.dir");

	protected WebDriverImpl webDriverImpl = new WebDriverImpl();
	
	protected String pathScreenshots = projectPath + "/screenshots/";
	
	protected WebDriver driver = webDriverImpl.connectDriver();


	@BeforeSuite
	public void init() {
		System.out.println("Before Suite");
		Log.startLog("Test Suite is starting");
		

		
		Log.info("Deleting Cookies");
		driver.manage().deleteAllCookies();
		
		Log.info("Maximizing the browser window");
		driver.manage().window().maximize();
		
		Log.info("Applying the implicit wait during 10 seconds");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
	}
	
	@AfterSuite
	public void end() {
		try {
			System.out.println("After Suite");
			Log.endLog("Test Suite is ending");
		}
		catch(WebDriverException we) {
			Log.fatal(we.getMessage());
		}
		finally {
			if(driver !=null) {

				driver = null;
			}
		}
		
	}
	
	@BeforeTest
	public void setup() {
		
		Log.info("Open the web site to test");
		//driver.get("file:///" + projectPath + "/ejercicio/exercise.html");
		driver.get("https://the-internet.herokuapp.com/");
		CommonUtilities.sleepByNSeconds(5);

	}
	
	@AfterTest
	public void teardown() {
		try {
			driver.close();
		}
		catch(Exception e) {
			
		}
		
	}
	
	@AfterMethod
	public void takeScreenshotOnFailure(ITestResult res) {
		if(res.getStatus() == ITestResult.FAILURE) {
			Log.fatal("Taking screenshot of the failure with status as " + res.getStatus());
			CommonUtilities.takeScreenshot(driver, this.pathScreenshots, "FAILURE"+res.getName());
		}
	}
	
}
