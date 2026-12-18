package Pages;

import java.util.List;

import org.openqa.selenium.By;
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
		
		
		//----------------------------------------------------------------------------------------------------------
		
		driver.findElement(
			    AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
			    )
			);

			By addToCart = AppiumBy.id(
			    "com.androidsample.generalstore:id/productAddCart"
			);

			int added = 0;

			while (added < 3) {

			    List<WebElement> nextProducts = driver.findElements(addToCart);

			    boolean clicked = false;

			    for (int i1 = 0; i1 < nextProducts.size(); i1++) {

			        // Fetch fresh list before accessing an index
			        nextProducts = driver.findElements(addToCart);

			        if (i1 >= nextProducts.size()) {
			            break;
			        }

			        WebElement button = nextProducts.get(i1);

			        if (button.getText().equalsIgnoreCase("ADD TO CART")) {
			            button.click();
			            added++;
			            clicked = true;
			            break;
			        }
			    }

			    if (added == 3) {
			        break;
			    }

			    if (!clicked) {
			        // Scroll to find additional products
			        driver.findElement(
			            AppiumBy.androidUIAutomator(
			                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
			            )
			        );
			    }
			}
		//----------------------------------------------------------------------------------------------------------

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
