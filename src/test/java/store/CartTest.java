package store;

import java.math.BigDecimal;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.CartPage;

public class CartTest extends BaseTest {

	@Test
	public void verifyCartPageProductCount() {
		loginAndNavigateToProducts();
		int count = cartPage.getCartProductSize();
		Assert.assertEquals(count, 3);
	}

	@Test
	public void verifyUserCanNavigateToWebsite() throws InterruptedException {

		// Add products
		// Navigate to cart
		loginAndNavigateToProducts();

		productPage.getNextPageTitle();
		cartPage.clickVisitWebsite();
		// Assert.assertEquals(currentPkg, "com.android.chrome");
		Assert.assertTrue(driver.currentActivity().contains("WebViewActivity"));
	}

	@Test
	public void verifyTotalPurchaseAmount() {

		loginAndNavigateToProducts();

		// Add products

		int cartProducts = productPage.addProductsToCart();

		productPage.openCart(cartProducts);

		double actualSum = cartPage.getProductsSum();

		double displayedTotal = cartPage.getDisplayedTotal();
		Assert.assertEquals(Math.round(displayedTotal * 100.0) / 100.0, Math.round(actualSum * 100.0) / 100.0);

	}

	@Test
	public void verifyTAndCPopup() {
		loginAndNavigateToProducts();
		int cartProducts = productPage.addProductsToCart();
		productPage.openCart(cartProducts);
		boolean isdisplayed = cartPage.getTAndC();
		Assert.assertTrue(isdisplayed, "Terms and Conditions popup is not displayed");
		cartPage.closeTermsPopup();
	}

}
