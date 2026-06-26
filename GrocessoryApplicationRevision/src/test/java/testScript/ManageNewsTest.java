package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import project.BaseClass;
import utility.ExcelUtility;

public class ManageNewsTest extends BaseClass{
	HomePage home;
	ManageNewsPage news;
	@Test(description="user is trying to add new news")
public void verifyWhetherUserIsAbleToAddNews() throws IOException {
	String usernamevalue=ExcelUtility.getStringData(0, 0,"LoginPage");		
	String passwordvalue=ExcelUtility.getStringData(0, 1,"LoginPage" );
	LoginPage login =new LoginPage(driver);	
	login.enterusername(usernamevalue).enterpassword(passwordvalue);
	home=login.clicksignin();
	
	news=home.clickMoreInfoManageNews();
	String newNews=ExcelUtility.getStringData(0, 0, "NewsPage");
	
	news.clickNewButton().enterNewNews(newNews).clickSaveNewsButton();
	Boolean alertSaveDisplayed =news.newNewsSavedIsDisplayed();
	Assert.assertTrue(alertSaveDisplayed, Constant.ERRORINADDNEWNEWS);
}
	@Test(description="user is trying to search newly added news")
	public void verifyWhetherIUserIsAbleToSearchNews() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(0, 0,"LoginPage");		
		String passwordvalue=ExcelUtility.getStringData(0, 1,"LoginPage" );
		LoginPage login =new LoginPage(driver);	
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home=login.clicksignin();
		news=home.clickMoreInfoManageNews();
		String newNews=ExcelUtility.getStringData(0, 0, "NewsPage");
		news.clickSearchButton().enterNewNewsAdded(newNews).clickSearchNewsButton();
		Boolean newsDisplayed =news.newNewsSavedIsDisplayed();
		Assert.assertTrue(newsDisplayed, Constant.ERRORINDISPLAYNEWNEWS);
	}
}
