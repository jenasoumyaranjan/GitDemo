package com.selenium.example.SeleniumFrameworkDesign.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.selenium.example.SeleniumFrameworkDesign.AbstractComponent.AbstractComponent;

public class ProductCataloge extends AbstractComponent {
	WebDriver driver;

	public ProductCataloge(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".mb-3")
	List<WebElement> products;

	@FindBy(css = ".ng-animating")
	WebElement spinner;

	By productBy = By.cssSelector(".mb-3");
	By addToCart = By.xpath("//button[@class='btn w-10 rounded']");
	By toastMessage = By.id("toast-container");

//	@FindBy(css = ".toast-container")
//	WebElement confirmationMessage;

	public List<WebElement> getProductList() {
		waitForElementToAppear(productBy);
		return products;
	}

	public WebElement getProductByName(String productName) {
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.xpath("//h5/b")).getText().equals(productName)).findFirst()
				.orElse(null);
		return prod;
	}

	public void addProductToCart(String ProductName) throws InterruptedException {

		WebElement prod = getProductByName(ProductName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
	}

//	public String getConfimationMessage() {
//		return confirmationMessage.getText();
//	}

}
