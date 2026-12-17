package store;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.CartPage;
import Pages.ProductPage;
import io.appium.java_client.AppiumBy;
import utils.WaitUtils;

public class ProductTest extends BaseTest{
	
	
	@Test
	public void getHomePage() {
		
        String title=productPage.getProductPage();
        Assert.assertEquals(title, "Products", "Failed to navigate to Home page");
	}

	@Test
	public void checkAddToCart() {
		loginAndNavigateToProducts();
		String text=productPage.getTextAfterAddToCart();
		Assert.assertEquals(text, "ADDED TO CART");		
	}
	
	@Test
	public void checkNextPage() {
		loginAndNavigateToProducts();
		String title = productPage.getNextPageTitle();
		Assert.assertEquals(title, "Cart");
	
	}
	
	@Test
	public void verifyEmptyCartToastMessage() {
		loginAndNavigateToProducts();
		productPage.clickCart();
	    Assert.assertEquals(
	            productPage.getToastMessage(),
	            "Please add some product at first");
	}
	
}
