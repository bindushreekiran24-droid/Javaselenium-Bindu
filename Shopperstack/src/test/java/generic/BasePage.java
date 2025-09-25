package generic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.beust.jcommander.Parameters;

import PageObject.HomePageObjects;
import PageObject.LoginPageObjects;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage 
{
public WebDriver driver;
public HomePageObjects hp;
@Parameters("BrowserName")
@BeforeClass
public void launch(String BrowserName)
{
	if(BrowserName.equals("chrome")) {
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	}	
}
else if(BrowserName.equals("firefox")) {
	WebDriverManager.firefoxdriver().setup();
	driver=new FirefoxDriver();
}
@BeforeMethod
public void launchApplication()
{
	driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
	login();
}
public void login()
{
	LoginPageObjects lp=new LoginPageObjects(driver);
	lp.enterUsn("student");
	lp.enterPwd("Password123");
	lp.clickLogin();
}
@AfterMethod
public void lgText()
{
	HomePageObjects hp1=new HomePageObjects(driver);
	hp1.fetchText();
	
}
public void logout()
{
	HomePageObjects hp=new HomePageObjects(driver);
	hp.clickLogout();
}
@AfterClass
public void closeBrowser()
{
	driver.quit();
}
}
