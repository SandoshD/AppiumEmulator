package sd;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AppiumDriverManager {
	
	private static final ThreadLocal<AndroidDriver> driverThreadLocal = new ThreadLocal<>();

	public void setupAndInvokeDriver(boolean withApp) {
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(GenericWrapper.deviceName);
		if(withApp) {options.setApp(GenericWrapper.apkPath);}
		options.setCapability("chromedriverExecutable",
			    "C:\\Users\\HP\\Learning-workspace\\appium\\src\\test\\java\\resources\\chromedriver.exe");		
		String browser = System.getProperty("browser", "Chrome");
		if(!withApp) {options.setCapability("browserName", browser);}
		
		URL appiumServerURL = null;
		try {
			appiumServerURL = new URL("http://"+GenericWrapper.ip+":"+GenericWrapper.port);
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		AndroidDriver driver = new AndroidDriver(appiumServerURL, options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driverThreadLocal.set(driver);	
	}
	
	public static AndroidDriver getDriver() {
		return driverThreadLocal.get();
	}
	
	public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            System.out.println("Driver quit for thread: " + Thread.currentThread().getId());
            driverThreadLocal.remove(); 
        }
	}
}
