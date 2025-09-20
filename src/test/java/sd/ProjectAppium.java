package sd;

import java.awt.RenderingHints.Key;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.functions.ExpectedCondition;
import net.bytebuddy.asm.Advice.Enter;

public class ProjectAppium extends GenericWrapper{
	
	@Test
	public void firstTestCase() {
		
		AndroidDriver driver = AppiumDriverManager.getDriver();
		
		WebElement countryDropDown = driver.findElement(AppiumBy.id("android:id/text1"));
		ElementAccess.clickElement(countryDropDown);
		
		ElementAccess.scrollToElement("\"Bahrain\"");
		
		WebElement country = driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='Bahrain']"));
		ElementAccess.clickElement(country);
		
		WebElement letsShop = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/btnLetsShop"));
		ElementAccess.clickElement(letsShop);
		
		String toast = driver.findElement(By.xpath("//android.widget.Toast")).getAttribute("name");
		Assert.assertTrue(toast.contains("Please enter your name"));
		
		WebElement name = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/nameField"));	
		ElementAccess.enterValue(name,"test");
		driver.hideKeyboard();
		
		ElementAccess.clickElement(letsShop);
		
		ElementAccess.scrollToElement("\"PG 3\"");
		WebElement itemFirst = driver.findElement(By.xpath("//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productName' and @text='PG 3']"));
		
		List<WebElement> elements = driver.findElements(By.xpath("//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productName']"));
		
		for(int i=1; i<=elements.size();i++) {
			String elementName = driver.findElement(By.xpath("(//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productName'])["+i+"]")).getText();
			if(elementName.equalsIgnoreCase("PG 3")) {
				driver.findElement(By.xpath("(//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productAddCart'])["+i+"]")).click();
			}
		}
		
		WebElement cartbutton = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart"));
		ElementAccess.clickElement(cartbutton);
		
		WebElement cartPage = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/toolbar_title"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.attributeContains(cartPage, "text", "Cart"));	
	}
	
	@Test
	public 
	void calcualtionTestCase() throws InterruptedException {
		
		AndroidDriver driver = AppiumDriverManager.getDriver();
		
		Thread.sleep(10000);
		ElementAccess.navigateViaActivity("com.androidsample.generalstore/com.androidsample.generalstore.AllProductsActivity");
		Thread.sleep(10000);
				
		for(int i=1; i<=2;i++) {
				driver.findElement(By.xpath("(//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productAddCart'])["+i+"]")).click();
			}
		
		
		WebElement cartbutton = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart"));
		ElementAccess.clickElement(cartbutton);
		Thread.sleep(10000);
		WebElement cartPage = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/toolbar_title"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.attributeContains(cartPage, "text", "Cart"));	
		
//		double totalSum = 0.0;
//		for(int i=1; i<=2;i++) {
//			String value = driver.findElement(
//	                By.xpath("(//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productPrice'])[" + i + "]")).getText();
//			totalSum = totalSum + Double.parseDouble(value.substring(1));
//		}
//		
//		double finalSum = Double.parseDouble(driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/totalAmountLbl")).getText().substring(1));
//		Assert.assertEquals(finalSum, totalSum);
//		
//		ElementAccess.longPressElement(driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/termsButton")));
//		wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("android:id/button1")));	
//		driver.findElement(AppiumBy.id("android:id/button1")).click();
		
		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/btnProceed")).click();
		Thread.sleep(10000);
		Set<String> windows = driver.getContextHandles();
		for(String window: windows) {
			System.out.println(window);
		}
		
		Thread.sleep(10000);
		driver.context("WEBVIEW_com.androidsample.generalstore");
		driver.findElement(By.name("q")).sendKeys("Test");
		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(5000);
		driver.context("NATIVE_APP");Thread.sleep(5000);
		
	}
	
	@Test
	public void browserTest() {
		AndroidDriver driver = AppiumDriverManager.getDriver();

		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.xpath("//button[@aria-label='Toggle navigation']")).click();
		
		driver.findElement(By.xpath("//a[@routerlink='/products']")).click();
		
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,1000)", "");
	}

}
