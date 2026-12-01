package Basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Baseclass {
	
	public static ExtentReports extent;
	public static ExtentTest test;
	public static WebDriver driver;
	public String url="https://qademo.com/";
	
	@BeforeSuite
	public void browser_launch()
	{
		extent=Reporterclass.sam();
		driver=new ChromeDriver();
		driver.get(url);driver.manage().window().maximize();
	}
	
	@AfterSuite
	public void teardown()
	{
		driver.quit();
		extent.flush();
	}

}


