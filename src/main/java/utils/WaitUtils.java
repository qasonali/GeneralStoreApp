package utils;

import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.android.AndroidDriver;

public class WaitUtils {

        private AndroidDriver driver;
	    private WebDriverWait wait;

	    public WaitUtils(AndroidDriver driver) {
	        this.setDriver(driver);
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    public WebElement waitForVisibility(By locator) {
	        return wait.until(
	                ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    public WebElement waitForClickable(By locator) {
	        return wait.until(
	                ExpectedConditions.elementToBeClickable(locator));
	    }

	    public boolean waitForInvisibility(By locator) {
	        return wait.until(
	                ExpectedConditions.invisibilityOfElementLocated(locator));
	    }
	    public List<WebElement> waitForList(By locator) {
	        return wait.until(
	                ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	    }

		public AndroidDriver getDriver() {
			return driver;
		}

		public void setDriver(AndroidDriver driver) {
			this.driver = driver;
		}
	}

