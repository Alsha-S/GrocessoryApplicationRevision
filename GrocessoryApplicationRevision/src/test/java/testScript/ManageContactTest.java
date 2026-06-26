package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageContacPage;
import project.BaseClass;
import utility.ExcelUtility;

public class ManageContactTest extends BaseClass{
	HomePage home;
	ManageContacPage contact;
	@Test
public void verifyWhetherUserIsAbleToEditContactDetails() throws IOException {
	String usernamevalue=ExcelUtility.getStringData(0, 0,"LoginPage");		
	String passwordvalue=ExcelUtility.getStringData(0, 1,"LoginPage" );
	LoginPage login =new LoginPage(driver);	
	login.enterusername(usernamevalue).enterpassword(passwordvalue);
	home=login.clicksignin();
	contact=home.clickMoreInfoContact();
	contact.clickActionButton().enterEmailInfo().enterDeliveryLimit().clickUpdateButton();
	Boolean alertdisplayed = contact.alertSuccessfulDisplayed();
	Assert.assertTrue(alertdisplayed, Constant.UPDATEMANADECONTACTERROR);
}
}
