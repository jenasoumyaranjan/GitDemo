package com.selenium.example.SeleniumFrameworkDesign.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.selenium.example.SeleniumFrameworkDesign.CartPage;
import com.selenium.example.SeleniumFrameworkDesign.CheckoutPage;
import com.selenium.example.SeleniumFrameworkDesign.OrderPage;
import com.selenium.example.SeleniumFrameworkDesign.confirmationPage;
import com.selenium.example.SeleniumFrameworkDesign.pageobject.ProductCataloge;

import SeleniumFrameworkDesign.TestComponents.BaseTest;

public class SubmitOrderTest extends BaseTest {

	String productName = "ZARA COAT 3";
	@Test(dataProvider="getData")
	public void submitOrder(HashMap<String,String>input) throws InterruptedException, IOException
	{
		
		ProductCataloge ProductCataloge = landingpage.loginApplication(input.get("email"),input.get("password"));
		List<WebElement> products = ProductCataloge.getProductList();
		ProductCataloge.addProductToCart(input.get("product"));
		CartPage cartPage = ProductCataloge.goToCartpage();

		Boolean match = cartPage.VerifyProductToDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartPage.goToCheckout();
		checkoutpage.selectCountry("India");
		confirmationPage confirmationPage = checkoutpage.submitOrder();
		String confirmMessage = confirmationPage.getConfimationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistroyTest()
	{
		ProductCataloge ProductCataloge = landingpage.loginApplication("jenasoumyaranjan316@gmail.com", "Liku@123");
		OrderPage orderpage = ProductCataloge.goToOrderspage();
		Assert.assertTrue(orderpage.VerifyOrderToDisplay(productName));
		
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email","jenasoumyaranjan316@gmail.com" );
//		map.put("password", "Liku@123");
//		map.put("product", "ZARA COAT 3");
//		return new Object[][] {{map}};
     
		List<HashMap<String,String>>data = getjsonDataToMap(System.getProperty("user.dir")+"//src//test//java//SeleniumFrameworkDesign//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)}};
	}
	

}
