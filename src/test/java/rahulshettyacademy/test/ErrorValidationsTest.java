package rahulshettyacademy.test;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{

	@Test(groups = {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException {
		
		String productName = "ZARA COAT 3";
		landingPage.loginApplication("tanzeem@rahulshettyacademy.com", "@Rahulshettyacademy");	// NOTE: Pass wrong credentials
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		
	}
	
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {

		String productName = "ZARA COAT 3";
		
		ProductCatalogue productCatalogue = landingPage.loginApplication("tanzeem@tanzeem.com", "@Rahulshettyacademy1");
	
		List<WebElement> products = productCatalogue.getProductLists();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goTocartPage();

		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");	// This is just to cover a negative case.
		Assert.assertFalse(match);

		
	}

}
