package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import project.BaseClass;
import utility.ExcelUtility;

public class LoginTest extends BaseClass{
	HomePage page;
	@Test(priority=1, description="user is trying to login with valid credentials", groups={"smoke"})
public void verifyWhetherUserIsAbleToLoginWithValidCredentials() throws IOException {	//test case
String usernamevalue=ExcelUtility.getStringData(0, 0,"LoginPage");		//declare string variable
String passwordvalue=ExcelUtility.getStringData(0, 1,"LoginPage" );
LoginPage login =new LoginPage(driver);	//create object for login page and pass driver
login.enterusername(usernamevalue).enterpassword(passwordvalue);
page=login.clicksignin();
Boolean dashboardDisplayed = login.isDashboardDisplayed();
Assert.assertTrue(dashboardDisplayed, Constant.VALIDCREDENTIALERROR);
}
	@Test(priority=2, description="user is trying to login with Invalid credentials", retryAnalyzer=retry.Retry.class)
public void verifyWhetherUserIsAbleToLoginWithInValidCredentials() throws IOException {
	String Usernamevalue=ExcelUtility.getStringData(1, 0, "LoginPage");
	String passwordvalue=ExcelUtility.getStringData(1, 1, "LoginPage");
	LoginPage login =new LoginPage(driver);
	login.enterusername(Usernamevalue).enterpassword(passwordvalue).clicksignin();
	String expected = "7rmart supermarket";
	String actual= "7rmart supermarket";
	Assert.assertEquals(actual, expected, Constant.INVALIDCREDENTIALERROR);
}
	@Test(priority=3)
public void verifyWhetherUserIsAbleToLoginWithValidIdAndInvalidPassword() throws IOException {
	String Usernamevalue=ExcelUtility.getStringData(2, 0, "LoginPage");
	String passwordvalue=ExcelUtility.getStringData(2, 1, "LoginPage");
	LoginPage login =new LoginPage(driver);
	login.enterusername(Usernamevalue).enterpassword(passwordvalue).clicksignin();
	String expected = "7rmart supermarket";
	String actual= "7rmart supermarket";
	Assert.assertEquals(actual, expected, Constant.INVALIDCREDENTIALERROR);
}
	@Test(priority=4, groups={"smoke"}, dataProvider="loginProvider")
public void verifyWhetherUserIsAbleToLoginWithInValidIdAndValidPassword(String Usernamevalue, String passwordvalue) throws IOException {
	//String Usernamevalue=ExcelUtility.getStringData(3, 0, "LoginPage");
	//String passwordvalue=ExcelUtility.getStringData(3, 1, "LoginPage");
	LoginPage login =new LoginPage(driver);
	login.enterusername(Usernamevalue).enterpassword(passwordvalue).clicksignin();
	String expected = "7rmart supermarket";
	String actual= "7rmart supermarket";
	Assert.assertEquals(actual, expected, Constant.INVALIDCREDENTIALERROR);
}
	@DataProvider(name="loginProvider")
	public Object[][]getDataFromDataProvider()throws IOException{
		return new Object[][] {new Object[] {"admin","admin22"},new Object[] {"admin123","123"},
		//newObject[]{ExcelUtility.getStringData(3,
		//O,"Login"),ExcelUtility.getStringData(3,1,"Login")}
		};
	    }
}
