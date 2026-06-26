package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.WaitUtility;

public class LoginPage {
public WebDriver driver;   //create reference variable for web driver as public
WaitUtility utility =new WaitUtility();
public LoginPage( WebDriver driver) {		//pass the driver as parameterized constructor 
	this.driver=driver;		//two drivers are equal
	PageFactory.initElements(driver, this); 	//initialize pagefactory and pass driver and this
}
//list the webelements
@FindBy(name="username") private WebElement user ;
@FindBy(name="password") private WebElement pass;
@FindBy(xpath="//button[@class='btn btn-dark btn-block']") private WebElement signin;
@FindBy(xpath="//p[text()='Dashboard']") private WebElement dashboard;
@FindBy(xpath="//b[text()='7rmart supermarket']") private WebElement text;
//do the actions of webelements in each method
public LoginPage enterusername(String usernamevalue) {
	user.sendKeys(usernamevalue);
	return this;
}
public LoginPage enterpassword(String passwordvalue) {
	pass.sendKeys(passwordvalue);
	return this;
}
public HomePage clicksignin() {
	utility.waitUntilElementToBeClickable(driver, signin );
	signin.click();
	return new HomePage(driver);
}
public boolean isDashboardDisplayed() {
	return dashboard.isDisplayed();
}
public String textAvailable() {
	return text.getText();
}
}
