package GenericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import ObjectRepo.HomePage;
import ObjectRepo.LoginPage;

@Test
public class BaseClass {
	
	public WebDriver driver;
	public SeleniumUtility sUtil = new SeleniumUtility();
	public PropertiesUtility pUtil = new PropertiesUtility();
	public ExcelUtility eUtil = new ExcelUtility();
	
	@BeforeSuite
	public void createDBConnection() {
		System.out.println("DB Connection created");
	}
	
	@BeforeClass
	public void launchBrowser() throws IOException {
	    driver = new ChromeDriver();
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 15);
		String URL = pUtil.getDataFromPropertiesFile("url");
		sUtil.accessApplication(driver, URL);
		System.out.println("Browser launched Successfully");
	}
	
	@BeforeMethod
	public void loginApplication() throws IOException {
		String UN = pUtil.getDataFromPropertiesFile("username");
		String PWD = pUtil.getDataFromPropertiesFile("password");
		LoginPage lp = new LoginPage(driver);
		lp.LoginToApplication(UN, PWD);
		System.out.println("Login Successfully ");
	}
	
	@AfterMethod
	public void logoutOperation() {
		HomePage hp = new HomePage(driver);
		hp.clickProfileMenu();
		hp.logoutOption(driver);
		System.out.println("Logout Operation Successfully");
	}
	
	@AfterClass
	public void closeBrowser() {
		driver.quit();
		System.out.println("Browser clossed Successfully");
	}
	
	@AfterSuite
	public void closedDBConnection() {
		System.out.println("DB connection clossed Successfully");
	}

}
