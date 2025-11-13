package StepDefinition;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.dockerjava.api.model.Driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObject.Login_Page;

public class Base{
	protected static WebDriver driver = new ChromeDriver();
	
	
	public String propertyMethod(String key) throws FileNotFoundException, IOException {
	Properties prop =new Properties();
	prop.load(new FileInputStream(getPropertyPath()+"/Configuration/configure.properties"));
	String value = prop.getProperty(key);
	return value;
	}
	public String getPropertyPath() {
		return System.getProperty("user.dir");
	}
	
	
	//1. Launch browser
	public static void browserLaunch() {
//		WebDriverManager.chromedriver().setup();
//		driver=new ChromeDriver();
	}
	//Max the Screen
	public void ScreenMax() {
		driver.manage().window().maximize();
	}
	//LaunchTime
	public void launchTime() {
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	}
	
	public void getURL(String url) {
		driver.get(url);
	}
	
	public void actionsClass() {

		Actions a = new Actions(driver);
		
	}
	public void Load() throws InterruptedException {
		Thread.sleep(1500);
	}
	

	

}
