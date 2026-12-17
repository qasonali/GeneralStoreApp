package store;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.CartPage;
import Pages.LoginPage;
import io.appium.java_client.AppiumBy;
import utils.WaitUtils;

public class LoginPageTest extends BaseTest {

	@Test
	public void fillForm() {
		LoginPage loginPage = new LoginPage(driver);
		String gender = loginPage.login("Albania", "Sonali", "Female");
		if (gender.equals("Female")) {
			Assert.assertEquals(loginPage.getFemaleCheck(), "true");
			Assert.assertEquals(loginPage.getMaleCheck(), "false");
		} else {
			Assert.assertEquals(loginPage.getMaleCheck(), "true");
			Assert.assertEquals(loginPage.getFemaleCheck(), "false");
		}
	}

	@Test
	public void verifyHomePage() {
		loginAndNavigateToProducts();
		LoginPage loginPage = new LoginPage(driver);
		String title = loginPage.getHomePage();
		Assert.assertEquals(title, "Products", "Failed to navigate to Home page");
	}



	/*
	 * @Test public void verifyCartItemCount() { loginAndNavigateToProducts();
	 * LoginPage loginPage = new LoginPage(driver); String itemCount =
	 * loginPage.getItemCount(); Assert.assertEquals(itemCount, 2); }
	 * 
	 * public void verifyCartProductNames() { loginAndNavigateToProducts();
	 * LoginPage loginPage = new LoginPage(driver); int itemCount =
	 * loginPage.getCartItems(); Assert.assertEquals(itemCount, 2); }
	 */}
