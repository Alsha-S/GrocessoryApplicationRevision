package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utility.PageUtility;

public class AdminPage{
public WebDriver driver;
PageUtility page=new PageUtility();
public AdminPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']") private WebElement newbutton;
@FindBy(id="username") private WebElement adminUsername;
@FindBy(id="password") private WebElement adminPassword;
@FindBy(id="user_type") private WebElement userType;
@FindBy(xpath="//button[@class='btn btn-block-sm btn-danger' and @name='Create']") private WebElement save;
@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']") private WebElement search;
@FindBy(id="un") private WebElement searchUsername;
@FindBy(id="ut") private WebElement searchUsertype;
@FindBy(xpath="//button[@class='btn btn-block-sm btn-danger' and @name='Search']") private WebElement searchbutton;
@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']") private WebElement adminAlertText; 
@FindBy(xpath="//td[text()='anagha']") private WebElement searchResult;  //create webelement of the result shown 
public AdminPage clickNewButton() {
	newbutton.click();
	return this;
}
public AdminPage enterAdminUsername(String adminUser) {
	adminUsername.sendKeys(adminUser);
	return this;
}
public AdminPage enterAdminPassword(String adminPass) {
	adminPassword.sendKeys(adminPass);
	return this;
}
public AdminPage selectUserType() {
	page.selectDragDropWithValue(userType, "admin");
	return this;
}
public AdminPage clickSave() {
	save.click();
	return this;
}
public AdminPage clickSearchButton() {
	search.click();
	return this;
}
public AdminPage addUsername(String adminUser) {
	searchUsername.sendKeys(adminUser);
	return this;
}
public AdminPage addUsertype() {
	page.selectDragDropWithValue(searchUsertype, "admin");
	return this;
}
public AdminPage clickSecondSearchButton() {
	searchbutton.click();
	return this;
}
public boolean isAdmintextDisplayed() {
	return adminAlertText.isDisplayed();
}
public boolean issearchAdminTextDisplayed() {
	return searchResult.isDisplayed();
}

}
