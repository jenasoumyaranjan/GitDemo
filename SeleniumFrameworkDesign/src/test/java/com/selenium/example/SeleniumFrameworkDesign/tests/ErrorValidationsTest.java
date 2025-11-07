package com.selenium.example.SeleniumFrameworkDesign.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.example.SeleniumFrameworkDesign.CartPage;
import com.selenium.example.SeleniumFrameworkDesign.pageobject.ProductCataloge;

import SeleniumFrameworkDesign.TestComponents.BaseTest;
import SeleniumFrameworkDesign.TestComponents.Retry;

public class ErrorValidationsTest extends BaseTest {

	@Test(retryAnalyzer= Retry.class)
	public void LoginErrorValidation() throws InterruptedException, IOException
	{
		
		
		 landingpage.loginApplication("jenasoumyaranjan316@gmail.com", "Liku@13");
	Assert.assertEquals(landingpage.getErrorMessage(),"Incorrect email or password.");

		
	}
	@Test
	public void ProductErrorValidation() throws InterruptedException, IOException
	{
		String productName = "ZARA COAT 3";
		ProductCataloge ProductCataloge = landingpage.loginApplication("jenasoumyaranjan316@gmail.com", "Liku@123");
		List<WebElement> products = ProductCataloge.getProductList();
		ProductCataloge.addProductToCart(productName);
		CartPage cartPage = ProductCataloge.goToCartpage();

		Boolean match = cartPage.VerifyProductToDisplay("ZARA COAT 3");
		Assert.assertTrue(match);
		

}
}
