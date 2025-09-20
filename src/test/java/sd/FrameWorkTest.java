package sd;

import java.awt.RenderingHints.Key;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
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
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.functions.ExpectedCondition;
import net.bytebuddy.asm.Advice.Enter;
import pages.GeneralStore;

public class FrameWorkTest extends GenericWrapper{
	
	AndroidDriver driver;
	@BeforeMethod()
	public void preSetup() {
		driver = AppiumDriverManager.getDriver();
	}
	
	@Test(dataProvider = "getData")
	public void browserTest(HashMap<String,String> data) throws InterruptedException {
		
		Thread.sleep(5000);
		GeneralStore general = new GeneralStore(driver);
		general.enterName(data.get("name"));

	}
	
	@DataProvider
	public Object[][] getData() throws IOException{
		List<HashMap<String,String>> jdata = getJsonData(System.getProperty("user.dir")+ "//src//test//java//resources//Data.json");

		return new Object[][] {{jdata.get(0)},{jdata.get(1)}};
		
		//Read json - key value pair
		//Apache io common -> To convert json to string via file
		//Jackson blind -> To convert json string to hashmap
		//Iterate value from map & use it
		
		//browser stack integration - pending
	}

}
