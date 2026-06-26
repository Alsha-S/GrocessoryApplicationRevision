package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import pages.AdminPage;
import pages.HomePage;
import pages.LoginPage;
import project.BaseClass;
import utility.ExcelUtility;
import utility.RandomDataUtility;

public class AdminTest extends BaseClass{
	HomePage home;
	AdminPage admin;

@Test
public void verifyWhetherUserIsAbleToAddNewuser() throws IOException {
	String usernamevalue=ExcelUtility.getStringData(0, 0,"LoginPage");		
	String passwordvalue=ExcelUtility.getStringData(0, 1,"LoginPage" );
	LoginPage login =new LoginPage(driver);	
	login.enterusername(usernamevalue).enterpassword(passwordvalue);
	home=login.clicksignin();
	
	admin=home.clickMoreinfoadmin();
	RandomDataUtility random =new RandomDataUtility();
	String adminUser=random.randomUsername();
	String adminPass=random.randomPassword();
	admin.clickNewButton().enterAdminUsername(adminUser).enterAdminPassword(adminPass).selectUserType().clickSave();
	Boolean alertTextDisplayed = admin.isAdmintextDisplayed();
	Assert.assertTrue(alertTextDisplayed, Constant.ERRORINADDNEWUSER);
	
}
@Test
public void verifyWhetherUserIsAbleToSearchUser() throws IOException {
	String usernamevalue=ExcelUtility.getStringData(0, 0,"LoginPage");		
	String passwordvalue=ExcelUtility.getStringData(0, 1,"LoginPage" );
	LoginPage login =new LoginPage(driver);	
	login.enterusername(usernamevalue).enterpassword(passwordvalue);
	home=login.clicksignin();
	admin=home.clickMoreinfoadmin();
	String adminUser=ExcelUtility.getStringData(0, 0, "AdminPage");
	String adminPass=ExcelUtility.getStringData(0, 1, "AdminPage");
	admin.clickSearchButton().addUsername(adminUser).addUsertype().clickSecondSearchButton();
Boolean searchResultDisplayed = admin.issearchAdminTextDisplayed();
Assert.assertTrue(searchResultDisplayed, Constant.ERRORINSEARCHNEWUSER);
}
}
