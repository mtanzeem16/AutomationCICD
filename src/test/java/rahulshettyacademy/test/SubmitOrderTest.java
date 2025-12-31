package rahulshettyacademy.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {

// New comments added to test the CICD

	String productName = "ZARA COAT 3";
	
	@Test(dataProvider = "getData", groups = {"Purchase"})
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {
		
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
	
		//ProductCatalogue ProductCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProductLists();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goTocartPage();
		
		//CartPage CartPage = new CartPage(driver);
		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		
	}

	
	@Test(dependsOnMethods = {"submitOrder"})
	public void OrderHistoryTest() {
		
		//"ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("tanzeem@rahulshettyacademy.com", "@Rahulshettyacademy1");
		OrderPage orderPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
		
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
		
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)}, {data.get(1)}};
		
	}
	
	/*
	 * @DataProvider public Object[][] getData() {
	 * 
	 * return new Object[][] {{"tanzeem@rahulshettyacademy.com", "@Rahulshettyacademy1", "ZARA COAT 3"},
	 * {"tanzeem@rahulshettytanzeemacademy.com", "@Rahulshettyacademy1", "ADIDAS ORIGINAL"}};
	 * 
	 * }
	 */
	
	// next step
	
//	HashMap<String, String> map = new HashMap<String, String>();
//	map.put("email", "tanzeem@rahulshettyacademy.com");
//	map.put("password", "@Rahulshettyacademy1");
//	map.put("product", "ZARA COAT 3");
//	
//	HashMap<String, String> map1 = new HashMap<String, String>();
//	map1.put("email", "tanzeem@tanzeem.com");
//	map1.put("password", "@Rahulshettyacademy1");
//	map1.put("product", "ADIDAS ORIGINAL");
	
}
