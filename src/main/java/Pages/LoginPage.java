package Pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import utils.WaitUtils;

public class LoginPage {

	AndroidDriver driver;

	public LoginPage(AndroidDriver driver) {
		this.driver = driver;
	}

	public String login(String country, String name, String gender) {
		WaitUtils utils = new WaitUtils(driver);

		utils.waitForInvisibility(AppiumBy.id("com.androidsample.generalstore:id/splashscreen"));
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"android:id/text1\")")).click();
		driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"" + country + "\"));"))
				.click();
		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/nameField")).sendKeys(name);
		driver.hideKeyboard();
		//getSelectedRadioButton(gender);
        if(gender.equals("Female")) {
        	isFemaleChecked();
        }else {
        	isMaleChecked();
        }

		return gender;

	}

	public String getHomePage() {
		WaitUtils utils = new WaitUtils(driver);
		//utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/spinnerCountry"));
		WebElement title = utils.waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/toolbar_title"));

		return title.getText();

	}
//	public String getSelectedRadioButton(String gender) {
//		String choosenAttribute;
//		if (gender.equals("Female")) {
//			choosenAttribute = isFemaleChecked();
//		} else {
//			choosenAttribute = isMaleChecked();
//		}
//		return choosenAttribute;
//
//	}

	public String isFemaleChecked() {
		WaitUtils utils = new WaitUtils(driver);
		WebElement female;
		female = utils.waitForClickable(AppiumBy.xpath("//android.widget.RadioButton[@resource-id=\"com.androidsample.generalstore:id/radioFemale\"]"));
		female.click();
		
		return female.getAttribute("checked");
	}
	
	public String getMaleCheck() {
		WaitUtils utils = new WaitUtils(driver);
		WebElement male = utils.waitForClickable(AppiumBy.id("com.androidsample.generalstore:id/radioMale"));
		return male.getAttribute("checked");

	}
	public String getFemaleCheck() {
		WaitUtils utils = new WaitUtils(driver);
		WebElement female = utils.waitForClickable(AppiumBy.id("com.androidsample.generalstore:id/radioFemale"));
		return female.getAttribute("checked");

	}
	public String isMaleChecked() {
		WaitUtils utils = new WaitUtils(driver);
		WebElement male;
		male = utils.waitForClickable(AppiumBy.id("com.androidsample.generalstore:id/radioMale"));
		male.click();
		return male.getAttribute("checked");
	}
	
	
}
