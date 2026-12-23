package Pages;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import utils.CommonUtils;
import utils.WaitUtils;

public class CartPage {

	AndroidDriver driver;
	WaitUtils utils;

	public CartPage(AndroidDriver driver) {
		this.driver = driver;
		this.utils = new WaitUtils(driver);
	}

	public int getCartProductSize() {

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
		nextProducts.get(1).click();
		nextProducts.get(2).click();

		WebElement count = utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/counterText"));
		int c = Integer.parseInt(count.getText());
		System.out.println("Products count................." + c);

		if (c > 0)
			utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();

		List<WebElement> cartProducts = utils.waitForList(AppiumBy.id("com.androidsample.generalstore:id/productName"));

		/*
		 * System.out.println("Cart items = " + driver.findElements(
		 * AppiumBy.id("com.androidsample.generalstore:id/productName")) .size());
		 */

		return cartProducts.size();
	}

	public String clickVisitWebsite() throws InterruptedException {

		utils.waitForClickable(AppiumBy.xpath(
				"//android.widget.CheckBox[@text=\"Send me e-mails on discounts related to selected products in future\"]"))
				.click();
		utils.waitForClickable(AppiumBy
				.xpath("//android.widget.Button[@resource-id=\"com.androidsample.generalstore:id/btnProceed\"]"))
				.click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait.until(d -> "com.androidsample.generalstore".equals(((AndroidDriver) d).getCurrentPackage())
				&& ((AndroidDriver) d).currentActivity().contains("WebViewActivity"));

		return driver.currentActivity();

	}

	public String getTotalAmount() {
		WebElement price = utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/totalAmountLbl"));
		String amount = price.getText().replace("$", "");

		return amount;

	}

	public double getProductsSum() {

		List<WebElement> prices = driver.findElements(AppiumBy.id("com.androidsample.generalstore:id/productPrice"));

		double total = 0;

		for (WebElement price : prices) {
			// String amount = price.getText().replace("$", "");
			Double amount = CommonUtils.getFormattedAmount(price.getText());
			total += amount;
		}

		return total;
	}

	public double getDisplayedTotal() {
		// TODO Auto-generated method stub

		String total = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/totalAmountLbl")).getText();

		return Double.parseDouble(total.replace("$", ""));
	}

	public boolean getTAndC() {
		WebElement tnc = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/termsButton"));
		CommonUtils.longPressAction(tnc, driver);
		boolean isDisplayed=isTermsPopupDisplayed();
		return isDisplayed;
	}
	
	public boolean isTermsPopupDisplayed() {
	    return utils.waitForVisibility(
	        AppiumBy.id("com.androidsample.generalstore:id/alertTitle")).isDisplayed();
	}
	
	public void closeTermsPopup() {
	    utils.waitForClickable(
	        AppiumBy.id("android:id/button1")
	    ).click();
	}

}
