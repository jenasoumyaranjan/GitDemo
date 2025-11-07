package com.selenium.example.SeleniumFrameworkDesign.AbstractComponent;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.selenium.example.SeleniumFrameworkDesign.CartPage;
import com.selenium.example.SeleniumFrameworkDesign.OrderPage;

public class AbstractComponent {
	WebDriver driver;

	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css= "[routerlink*='cart']")
	WebElement cartheader;
	
	@FindBy(css= "[routerlink*='myorders']")
	WebElement orderheader;
	
	public void waitForElementToAppear(By findby)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
	}
	
	public void waitWebElementToAppear(WebElement findby)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findby));
	}
	
	public CartPage goToCartpage()
	{
		cartheader.click();
		CartPage cartpage = new CartPage(driver);
		return  cartpage;
	}
	
	public OrderPage goToOrderspage()
	{
		orderheader.click();
		OrderPage orderpage = new OrderPage(driver);
		return orderpage ;
	}
	
	public void waitForElementToDisappear(WebElement ele) throws InterruptedException
	{
		Thread.sleep(1000);
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
		//wait.until(ExpectedConditions.invisibilityOf(ele));
	}

}
