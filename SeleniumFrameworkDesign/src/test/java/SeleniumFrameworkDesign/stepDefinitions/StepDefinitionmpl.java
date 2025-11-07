package SeleniumFrameworkDesign.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.selenium.example.SeleniumFrameworkDesign.CartPage;
import com.selenium.example.SeleniumFrameworkDesign.CheckoutPage;
import com.selenium.example.SeleniumFrameworkDesign.confirmationPage;
import com.selenium.example.SeleniumFrameworkDesign.pageobject.LandingPage;
import com.selenium.example.SeleniumFrameworkDesign.pageobject.ProductCataloge;

import SeleniumFrameworkDesign.TestComponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionmpl extends BaseTest {

	public LandingPage landingpage;
	public ProductCataloge productCatalogue;
	public CartPage cartPage;
	public confirmationPage confirmationPage;

	@Given("I landed on Ecommerce page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		landingpage = launchApplication();
	}

	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password)

	{
		System.out.println("ok");
		productCatalogue = landingpage.loginApplication(username, password);
	}

	@When("^I add product (.+) to cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}

	@When("^Checkout (.+) and submit the order$")
	public void checkout_submit_order(String productName) {
		cartPage = productCatalogue.goToCartpage();

		Boolean match = cartPage.VerifyProductToDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartPage.goToCheckout();
		checkoutpage.selectCountry("India");
		checkoutpage.submitOrder();
	}

	@Then("{string} message is displayed")
	public void message_is_displayed(String string) {
		// Write code here that turns the phrase above into concrete actions
		driver.close();
	}

	@Then("{string} message is displayed on confirmationPage")
	public void message_is_displayed_on_confirmation_page(String string) {
		// Write code here that turns the phrase above into concrete actions
		driver.close();
	}
}
