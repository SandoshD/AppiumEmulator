package sd;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;
import com.google.errorprone.annotations.Immutable;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.options.UiAutomator2Options;

public class AppiumTestOne extends GenericWrapper {
	
	@Test
	public void appiumStart() throws URISyntaxException, MalformedURLException {
//		
//		DesiredCapabilities capabilities = new DesiredCapabilities();
//		capabilities.setCapability("platformName", "Android");
//		capabilities.setCapability("deviceName", "emulator-5554");
//		// ... other capabilities ...
//		capabilities.setCapability("adbExecTimeout", 60000); // Increased timeout
		
		AndroidDriver driver = AppiumDriverManager.getDriver();
		//driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/splashscreen")).click();
		
		WebElement countryDp = driver.findElement(By.id("android:id/text1"));
		ElementAccess.clickElement(countryDp);
		
		ElementAccess.scrollToElement("\"Austria\"");
		
		WebElement countryAustria = driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"android:id/text1\" and @text=\"Austria\"]"));
		ElementAccess.clickElement(countryAustria);
		
//		WebElement element = driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.androidsample.generalstore:id/btnLetsShop']"));
//		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
//		ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),
//		"duration",2000));
		
		
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Test");
		
		driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.androidsample.generalstore:id/btnLetsShop']")).click();

		WebElement imageFirst = driver.findElement(By.xpath("(//android.widget.ImageView[@resource-id='com.androidsample.generalstore:id/productImage'])[1]"));
		
		ElementAccess.swipeElement(imageFirst,"right");

	}
	
//	@Test()
//	public void longPress() {
//		//Codes for double guesture
//		AndroidDriver driver = getDriver();
//		WebElement element = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/splashscreen"));
//		
//		//Learnt - screen rotation, keys, copy clipboard
//		/*
//		 * ((JavascriptExecutor) driver).executeScript("mobile: LongClickGesture",
//		 * ImmutableMap.of("elementId",(RemoteWebElement)element).getId(),
//		 * "duration",2000);
//		 */
//	}
	
//	@Test
//	public void secondTest() throws MalformedURLException{
//        DesiredCapabilities capabilities = new DesiredCapabilities();
//        capabilities.setCapability("platformName", "Android");
//        capabilities.setCapability("deviceName", "PixelEmulator"); // Make sure this matches your emulator name
//        // Add other necessary capabilities like appPackage, appActivity, etc.
//        capabilities.setCapability("app", "C:\\Users\\HP\\Learning-workspace\\appium\\src\\test\\java\\resources\\ApiDemos-debug.apk");
//
////        capabilities.setCapability("appPackage", "com.example.yourapp");
////        capabilities.setCapability("appActivity", ".MainActivity");
//
//        // Add the adbExecTimeout capability
//        capabilities.setCapability("adbExecTimeout", 60000); // 60 seconds
//
//        URL appiumServerURL = new URL("http://192.168.29.78:4723");
//        AndroidDriver driver = new AndroidDriver(appiumServerURL, capabilities);
//
//        // Your test code will go here
//
//        driver.quit();
//    }
	
	@Test
	public void actionDefaultAppTest() {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		WebElement preference = driver.findElement(AppiumBy.accessibilityId("Preference"));
		ElementAccess.clickElement(preference);
		WebElement preferenceDependencies = driver.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']"));
		ElementAccess.clickElement(preferenceDependencies);
		WebElement checkBox = driver.findElement(AppiumBy.id("android:id/checkbox"));
		ElementAccess.clickElement(checkBox);
		WebElement wifiSettings = driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/title' and @text='WiFi settings']"));
		ElementAccess.clickElement(wifiSettings);
	}
	
	@Test
	public void gestureTest() {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		WebElement view = driver.findElement(AppiumBy.accessibilityId("Views"));
		ElementAccess.clickElement(view);
		
		//perform scroll
		ElementAccess.scrollToElement("\"Search View\"");
		ElementAccess.scrollToElement("\"Expandable Lists\"");

		
		WebElement expview = driver.findElement(AppiumBy.accessibilityId("Expandable Lists"));
		ElementAccess.clickElement(expview);
		WebElement cus = driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter"));
		ElementAccess.clickElement(cus);
		
		//Long press 
		WebElement longPress = driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']"));
		ElementAccess.longPressElement(longPress);
		
		WebElement presence = driver.findElement(By.id("android:id/title"));
		Assert.assertTrue(presence.isDisplayed());
	}
	
	@Test
	public void swipeTest() {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		WebElement view = driver.findElement(AppiumBy.accessibilityId("Views"));
		ElementAccess.clickElement(view);
		
		//perform scroll
		ElementAccess.scrollToElement("\"Gallery\"");

		
		WebElement gallery = driver.findElement(AppiumBy.accessibilityId("Gallery"));
		ElementAccess.clickElement(gallery);
		WebElement photos = driver.findElement(AppiumBy.accessibilityId("1. Photos"));
		ElementAccess.clickElement(photos);
		
				
		//swipe
		WebElement swipe = driver.findElement(By.xpath("(//android.widget.ImageView)[1]"));
		ElementAccess.swipeElement(swipe,"left");
		
		Assert.assertTrue(swipe.getAttribute("focusable").equals("true"));
	}
	
	@Test
	public void dragAndDropTest() {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		WebElement view = driver.findElement(AppiumBy.accessibilityId("Views"));
		ElementAccess.clickElement(view);
		
		//perform drag and drop
		WebElement dragAndDrop = driver.findElement(AppiumBy.accessibilityId("Drag and Drop"));
		ElementAccess.clickElement(dragAndDrop);
		WebElement drag = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
		ElementAccess.dragAndDrop(drag,650,580);				
	}
	
	@Test
	public void landscape() {
		AndroidDriver driver = AppiumDriverManager.getDriver();
//		WebElement preference = driver.findElement(AppiumBy.accessibilityId("Preference"));
//		ElementAccess.clickElement(preference);
//		WebElement preferenceDependencies = driver.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']"));
//		ElementAccess.clickElement(preferenceDependencies);
		
		ElementAccess.navigateViaActivity("io.appium.android.apis/io.appium.android.apis.preference.PreferenceDependencies");
		
		WebElement checkBox = driver.findElement(AppiumBy.id("android:id/checkbox"));
		ElementAccess.clickElement(checkBox);
		ElementAccess.switchToLandScape();
		WebElement wifiSettings = driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/title' and @text='WiFi settings']"));
		ElementAccess.clickElement(wifiSettings);
		WebElement wifiTextField = driver.findElement(By.xpath("//android.widget.EditText[@resource-id='android:id/edit']"));
		ElementAccess.copyPasteViaClipBoard("Tes", wifiTextField);
		ElementAccess.androidKeys(AndroidKey.ENTER);
	}

}
