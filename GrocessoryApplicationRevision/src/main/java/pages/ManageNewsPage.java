package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
public WebDriver driver;
public ManageNewsPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']") private WebElement newbutton;
@FindBy(id="news") private WebElement enternews;
@FindBy(xpath="//button[@type='submit']") private WebElement newsSaveButton;
@FindBy(xpath="//a[@class='btn btn-rounded btn-primary']") private WebElement searchnews;
@FindBy(xpath="//input[@class='form-control']") private WebElement searchaddednews;
@FindBy(xpath="//button[@class='btn btn-danger btn-fix']") private WebElement newssearchbutton;
@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']") private WebElement alertsave;
@FindBy(xpath="//td[text()='you are the hero of your life']") private WebElement newsdisplayed;
public ManageNewsPage clickNewButton() {
	newbutton.click();
	return this;
}
public ManageNewsPage enterNewNews(String newNews) {
	enternews.sendKeys(newNews);
	return this;
}
public ManageNewsPage clickSaveNewsButton() {
	newsSaveButton.click();
	return this;
}
public ManageNewsPage clickSearchButton() {
	searchnews.click();
	return this;
}
public ManageNewsPage enterNewNewsAdded(String newNews) {
	searchaddednews.sendKeys(newNews);
	return this;
}
public ManageNewsPage clickSearchNewsButton() {
	newssearchbutton.click();
	return this;
}
public boolean newNewsSavedIsDisplayed() {
	return alertsave.isDisplayed();
}
public boolean AddedNewsIsDisplayed() {
	return newsdisplayed.isDisplayed();
}
}
