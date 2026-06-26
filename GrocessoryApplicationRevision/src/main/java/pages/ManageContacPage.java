package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageContacPage {
public WebDriver driver;
public ManageContacPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath="//a[@class='btn btn-sm btn btn-primary btncss']") private WebElement actionButton;
@FindBy(id="email") private WebElement contactemail;
@FindBy(id="del_limit") private WebElement deliverylimit;
@FindBy(xpath="//button[@class='btn btn-block-sm btn-info']") private WebElement updatebutton;
@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']") private WebElement alertSuccessful;
public ManageContacPage clickActionButton() {
	actionButton.click();
	return this;
}
public ManageContacPage enterEmailInfo() {
	contactemail.clear();
	contactemail.sendKeys("efgh@gmail.com");
	return this;
}
public ManageContacPage enterDeliveryLimit() {
	deliverylimit.clear();
	deliverylimit.sendKeys("250");
	return this;
}
public ManageContacPage clickUpdateButton() {
	JavascriptExecutor js =(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click();", updatebutton);
	return this;
}
public boolean alertSuccessfulDisplayed() {
	return alertSuccessful.isDisplayed();
}
}
