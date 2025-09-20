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

public class AccessElement extends Utlis{
	
	private AndroidDriver driver;

	
	public AccessElement(AndroidDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}


	public  void enterValue(WebElement elementToClick, String value) {
		elementToClick.clear();
		elementToClick.sendKeys(value);
	}
	
	public  void clickElement(WebElement elementToClick) {
		elementToClick.click();
	}
	
	public  void longPressElement(WebElement elementToLongPress) {
		
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
		ImmutableMap.of("elementId",((RemoteWebElement)elementToLongPress).getId(),
		"duration",2000));
	}
	
	public  void swipeDown(WebElement elementToSwipeDown) {
		
		driver.executeScript("gesture: swipe", ImmutableMap.of("elementId",((RemoteWebElement) elementToSwipeDown).getId(),
                "percentage", 50,
                "direction", "down"));
	}
	
	public  void scrollToElement(String elemenTextName) {
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector())"
				+ ".scrollIntoView(text("+elemenTextName+"));"));
	}
	
	public  void swipeElement(WebElement elementToSwipe,String direction) {
		
		direction="down";
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture",
		ImmutableMap.of("elementId",((RemoteWebElement)elementToSwipe).getId(),
		"percent", 0.75, "direction", direction));
	}
	
	public  void scrollToBottom() {
		
		boolean canScrollMore;
		do {
		canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
			    "left", 100, "top", 100, "width", 200, "height", 200,
			    "direction", "down",
			    "percent", 3.0
			));
		}while(canScrollMore);
	}
	
	public  void dragAndDrop(WebElement element, int x,int y) {
		
		((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement) element).getId(),
			    "endX", x,
			    "endY", y
			));
	}
	
	public  void switchToLandScape() {
		
		driver.rotate(new DeviceRotation(0, 0, 90));
	}
	
	public  void copyPasteViaClipBoard(String text, WebElement element) {
		
		driver.setClipboardText(text);
		element.sendKeys(driver.getClipboardText());
	}
	
	public  void androidKeys(AndroidKey keyEvent) {
		
		driver.pressKey(new KeyEvent(keyEvent));
	}
		
//	public  void scrollToElementViaJs(AndroidDriver driver) {
//		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
//		ImmutableMap.of("elementId",((RemoteWebElement)elementToLongPress).getId(),
//		"duration",2000));
//	}

}
