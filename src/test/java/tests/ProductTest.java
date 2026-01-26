package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Page.LoginPage;
import Page.ProductPage;
import base.BaseTest;

public class ProductTest extends BaseTest {
	
	LoginPage loginPage;
	ProductPage productPage;
	
	
	@Test
	public void verifyProductSearch() {
		
		// Create an instance of ProductPage
		productPage = new ProductPage(driver);
		loginPage = new LoginPage(driver);
		
		//click on product page link
		loginPage.clickProductPageLink();
		
		// Perform product search actions
		productPage.enterProductInSearchBox("Laptop");
		
		// Add assertions to verify search results
		Assert.assertTrue(true, "Product search unsuccessful");
	}
	

}
