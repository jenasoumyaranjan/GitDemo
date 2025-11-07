package com.selenium.example.SeleniumFrameworkDesign.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.selenium.example.SeleniumFrameworkDesign.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent{
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	
	public ProductCataloge loginApplication(String email, String password)
	{
		
		userEmail.sendKeys(email);	
		passwordEle.sendKeys(password);
		submit.click();
		ProductCataloge ProductCataloge = new ProductCataloge(driver);
		return ProductCataloge;
		
				
	}
	
	public String getErrorMessage()
	{
		waitWebElementToAppear(errorMessage);
	return	errorMessage.getText();
	
	}
	
	
	public void Goto()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	
	
	
	
	
	
	
	
	
	
}












