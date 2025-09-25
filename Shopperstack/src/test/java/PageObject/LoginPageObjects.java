package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObjects {
@FindBy(xpath="//input[@name='username']")
private WebElement usnTf;
@FindBy(xpath="//input[@name='password']")
private WebElement pswTf;
@FindBy(xpath="//button[.='Submit']")
private WebElement loginBtn;

public LoginPageObjects(WebDriver driver)
{
	PageFactory.initElements(driver, this);
}
public void enterUsn(String usn)
{
	usnTf.sendKeys(usn);
}
public void enterPwd(String pwd)
{
	pswTf.sendKeys(pwd);
}
public void clickLogin()
{
	loginBtn.click();
}
}
