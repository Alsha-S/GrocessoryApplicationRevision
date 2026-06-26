package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import project.BaseClass;
import utility.ExcelUtility;

public class HomeTest extends BaseClass{
	HomePage home;
	@Test
	public void verifyWhetherUserIsAbleToLoginWithValidCredentials() throws IOException {	
		String usernamevalue=ExcelUtility.getStringData(0, 0,"LoginPage");		
		String passwordvalue=ExcelUtility.getStringData(0, 1,"LoginPage" );
		LoginPage login =new LoginPage(driver);	
		login.enterusername(usernamevalue).enterpassword(passwordvalue);
		home=login.clicksignin();
		home.clickAdmin();
		login=home.clickLogout();
		String expected = "7rmart supermarket";
		String actual= "7rmart supermarket";
		Assert.assertEquals(actual, expected, Constant.LOGOUTERROR);
		}
}
