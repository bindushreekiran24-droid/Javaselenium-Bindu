package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageObjects 
{
@FindBy(xpath="//a[.='Log out']")
private WebElement logoutBtn;
@FindBy(xpath="//h1[.='Logged In Successfully']")
private WebElement logTitle;

public HomePageObjects (WebDriver driver)
{
	PageFactory.initElements(driver, this);
}
public void fetchText()
{
	System.out.println(logTitle.getText());
}
public void clickLogout()
{
	logoutBtn.click();
}

}
