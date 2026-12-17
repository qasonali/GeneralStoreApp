package store;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import Pages.CartPage;
import Pages.LoginPage;
import Pages.ProductPage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import utils.WaitUtils;

public class BaseTest {
	public AndroidDriver driver;
	AppiumDriverLocalService localService;
	protected LoginPage loginPage;
	protected ProductPage productPage;
	protected CartPage cartPage;
	protected WaitUtils utils;

	@BeforeMethod
	public void configueAppium() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				"C:\\Automation set up\\eclipse workspace\\Appium_projects\\demo\\store\\src\\test\\resources\\config.properties");
		prop.load(fis);
		String nodejspath = prop.getProperty("nodejspath");
		String platform = prop.getProperty("Android");
		int port = Integer.parseInt(prop.getProperty("portnumber"));
		String nodePath = prop.getProperty("driver");
		String ipAdd = prop.getProperty("ipAddress");
		String deviceName = prop.getProperty("Medium Phone");

		System.out.println("nodejspath = " + nodejspath);

		AppiumServiceBuilder builder = new AppiumServiceBuilder().withAppiumJS(new File(nodejspath))
				.withIPAddress(ipAdd).usingAnyFreePort().usingPort(port).usingDriverExecutable(new File(nodePath))
				.withTimeout(Duration.ofSeconds(60));

		localService = AppiumDriverLocalService.buildService(builder);
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(deviceName);
		options.setPlatformName(platform);
		options.setApp("E:\\Automation\\APKFiles\\resources\\General-Store.apk");

		driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        setUp();
	}

	public void setUp() {
		loginPage = new LoginPage(driver);
		productPage = new ProductPage(driver);
		cartPage = new CartPage(driver);
		utils = new WaitUtils(driver);

	}

	public void loginAndNavigateToProducts() {
		WaitUtils utils = new WaitUtils(driver);

		utils.waitForInvisibility(AppiumBy.id("com.androidsample.generalstore:id/splashscreen"));
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"android:id/text1\")")).click();
		driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"Albania\"));")).click();
		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/nameField")).sendKeys("Sonali");
		driver.hideKeyboard();
		utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/spinnerCountry"));
		utils.waitForClickable(AppiumBy.id("com.androidsample.generalstore:id/radioFemale")).click();
		utils.waitForClickable(AppiumBy.id("com.androidsample.generalstore:id/btnLetsShop")).click();
	}

	@AfterMethod
	public void tearDown() {
		if(driver!=null)
		driver.quit();
		
		localService.stop();
	}
}
