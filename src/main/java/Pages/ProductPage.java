package Pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import utils.WaitUtils;

public class ProductPage {
    
	
	AndroidDriver driver;
	WaitUtils utils;
	
	public ProductPage(AndroidDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		utils=new WaitUtils(driver);
	}
	
	public String getProductPage() {
		WebElement title = utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/toolbar_title"));
		return title.getText();
	}
	
	public String getPageTitle() {
		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		WebElement title = utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/toolbar_title"));
		return title.getText();
	}
	
	public String getTextAfterAddToCart() {
		List<WebElement> products = driver.findElements(AppiumBy.xpath(
				"(//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productAddCart\"])"));
		products.get(0).click();
		WebElement addedtocartText = utils.waitForVisibility(AppiumBy.androidUIAutomator("new UiSelector().text(\"ADDED TO CART\")"));
		return addedtocartText.getText();
	}
	
	public int getCartItems() {
		utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/counterText")).click();
		List<WebElement> cartProducts = utils.waitForList(AppiumBy.xpath(
				"//android.support.v7.widget.RecyclerView[@resource-id=\"com.androidsample.generalstore:id/rvCartProductList\"]/android.widget.RelativeLayout"));
		return cartProducts.size();
	}
	
	public String getNextPageTitle() {
		List<WebElement> products = driver.findElements(AppiumBy.xpath(
				"(//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productAddCart\"])"));
		products.get(0).click();
		utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		WebElement title = utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/toolbar_title"));
		Assert.assertEquals(title.getText(), "Cart");
	    return title.getText();
	}

	public String getToastMessage() {
		utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		WebElement toast = driver.findElement(AppiumBy.xpath("//android.widget.Toast"));
		String toastMessage = toast.getAttribute("name");

		return toastMessage;
	}

	public int addProductsToCart(int i) {
		List<WebElement> products = driver.findElements(AppiumBy.xpath(
				"(//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productAddCart\"])"));
		products.get(0).click();
		System.out.println("Products................." + products.size());
		// Scroll down
		driver.findElement(
				AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

		// Get fresh elements after scroll
		List<WebElement> nextProducts = driver
				.findElements(AppiumBy.id("com.androidsample.generalstore:id/productAddCart"));

		// Click first visible ADD TO CART after scrolling
		nextProducts.get(0).click();
		nextProducts.get(1).click();
		nextProducts.get(2).click();

		WebElement count = utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/counterText"));
		int c = Integer.parseInt(count.getText());
		System.out.println("Products count................." + c);

		return c;
	}

	public int openCart(int cartSize) {
		if (cartSize > 0)
			utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();

		List<WebElement> cartProducts = utils.waitForList(AppiumBy.id("com.androidsample.generalstore:id/productName"));

		/*
		 * System.out.println("Cart items = " + driver.findElements(
		 * AppiumBy.id("com.androidsample.generalstore:id/productName")) .size());
		 */

		return cartProducts.size();	
		// TODO Auto-generated method stub
		
	}

	public void clickCart() {
		// TODO Auto-generated method stub
		utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();

		
	}

}
