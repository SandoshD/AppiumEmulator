package sd;

import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class ElementAccess {
	
	public static void enterValue(WebElement elementToClick, String value) {
		elementToClick.clear();
		elementToClick.sendKeys(value);
	}
	
	public static void clickElement(WebElement elementToClick) {
		elementToClick.click();
	}
	
	public static void longPressElement(WebElement elementToLongPress) {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
		ImmutableMap.of("elementId",((RemoteWebElement)elementToLongPress).getId(),
		"duration",2000));
	}
	
	public static void swipeDown(WebElement elementToSwipeDown) {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		driver.executeScript("gesture: swipe", ImmutableMap.of("elementId",((RemoteWebElement) elementToSwipeDown).getId(),
                "percentage", 50,
                "direction", "down"));
	}
	
	public static void scrollToElement(String elemenTextName) {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector())"
				+ ".scrollIntoView(text("+elemenTextName+"));"));
	}
	
	public static void swipeElement(WebElement elementToSwipe,String direction) {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		direction="down";
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture",
		ImmutableMap.of("elementId",((RemoteWebElement)elementToSwipe).getId(),
		"percent", 0.75, "direction", direction));
	}
	
	public static void scrollToBottom() {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		boolean canScrollMore;
		do {
		canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
			    "left", 100, "top", 100, "width", 200, "height", 200,
			    "direction", "down",
			    "percent", 3.0
			));
		}while(canScrollMore);
	}
	
	public static void dragAndDrop(WebElement element, int x,int y) {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement) element).getId(),
			    "endX", x,
			    "endY", y
			));
	}
	
	public static void switchToLandScape() {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		driver.rotate(new DeviceRotation(0, 0, 90));
	}
	
	public static void copyPasteViaClipBoard(String text, WebElement element) {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		driver.setClipboardText(text);
		element.sendKeys(driver.getClipboardText());
	}
	
	public static void androidKeys(AndroidKey keyEvent) {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		driver.pressKey(new KeyEvent(keyEvent));
	}
	
	//adb shell dumpsys window | find "mCurrentFocus" (from cmd prompt)
	public static void navigateViaActivity(String activityPath) {
		AndroidDriver driver = AppiumDriverManager.getDriver();
		((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of(
			    "intent",activityPath));
	}
	
	
//	public static void scrollToElementViaJs(AndroidDriver driver) {
//		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
//		ImmutableMap.of("elementId",((RemoteWebElement)elementToLongPress).getId(),
//		"duration",2000));
//	}

}
