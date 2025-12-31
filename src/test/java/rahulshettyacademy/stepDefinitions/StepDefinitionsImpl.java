package rahulshettyacademy.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class StepDefinitionsImpl extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	@Given("I landed on Ecommerce page")
	public void I_landed_on_Ecommerce_page() throws IOException {
		
		landingPage = launchApplication();		
	}
	
	@Given("Logged in with username {string} and password {string}")
	public void Logged_in_username_and_password (String username, String password){
		
		productCatalogue = landingPage.loginApplication(username, password);		
	}
	
	@When("I add product {string} to Cart")
	public void I_add_product_to_cart(String productName) throws InterruptedException {
		
		List<WebElement> products = productCatalogue.getProductLists();
		productCatalogue.addProductToCart(productName);
	}
	
	@When("Checkout {string} and submit the order")
	public void Checkout_submit_order(String productName) throws InterruptedException {
		
		CartPage cartPage = productCatalogue.goTocartPage();
		
		Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		confirmationPage = checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string) {
		
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.close();
	}
	
	@Then("^\"([^\"]*)\" message is displayed$")
	public void something_message_is_displayed(String strArg1) {
		
		Assert.assertEquals(strArg1, landingPage.getErrorMessage());
		driver.close();
	}
	
	
	
}
