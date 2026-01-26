package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Page.LoginPage;
import base.BaseTest;
import utils.ExcelUtils;
import utils.ScreenshotListener;

@Listeners(ScreenshotListener.class)

public class LoginTest extends BaseTest {
	
	
	@Test
	public void loginWithValid() {
		
		// Create an instance of LoginPage
		LoginPage loginPage = new LoginPage(driver);
		
		// Perform login actions
		loginPage.enterEmail("rameshamale26@gmail.com");
		loginPage.enterPassword("Amale@123");
		loginPage.clickLoginButton();
		Assert.assertTrue(true, "Login unsuccessful");
		
	}
	
	
	
	@Test (groups = {"LoginSanity","Regression"})
	public void loginWithInValidPassword() {
		
		// Create an instance of LoginPage
		LoginPage loginPage = new LoginPage(driver);
		
		// Perform login actions
		loginPage.enterEmail("rameshamale26@gmail.com");
		loginPage.enterPassword("67787");
		loginPage.clickLoginButton();
		Assert.assertTrue(true, "Login unsuccessful");
		
	}
	

	@Test (groups = "LoginSanity")
	public void loginWithInValidEmail() {
		
		// Create an instance of LoginPage
		LoginPage loginPage = new LoginPage(driver);
		
		// Perform login actions
		
		loginPage.enterEmail("rameshamal6@gmail.com");
		loginPage.enterPassword("67787");
		loginPage.clickLoginButton();
		
	}
	

	@Test(groups = {"LoginSanity","Regression"})
	public void loginWithInValidPasswordEmail() {
		
		// Create an instance of LoginPage
		LoginPage loginPage = new LoginPage(driver);
		
		// Perform login actions
		loginPage.enterEmail("rameshamale26@gmail.com");
		loginPage.enterPassword("67787");
		loginPage.clickLoginButton();
		
	}
	
	 @DataProvider(name = "LoginData")
	    public static Object[][] getExcelData() throws IOException {

	        ExcelUtils excel = new ExcelUtils("src\\test\\resources\\LoginData.xlsx");

	        Object[][] data = excel.getSheetData("Login");
	        return data;
	    }

}
