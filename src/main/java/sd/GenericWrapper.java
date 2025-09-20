package sd;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class GenericWrapper extends AccessElement {
	
    private static final Properties properties;
    private static final String propertyFilePath = "src/test/java/resources/Config.properties"; // Adjust path as needed

    static final String appiumServerPath;
    public static final String ip;
    public static final String apkPath;
    public static final String deviceName;
    public static final Integer port;
    
    public static AppiumDriverManager appiumDriverManager  = new AppiumDriverManager();
	
	public GenericWrapper() {
		super(AppiumDriverManager.getDriver());
	}
	
	/**
	 * The service needs to be up
	 * The driver should be managed 
	 * @throws MalformedURLException
	 */
	@BeforeSuite (alwaysRun = true)
	public void beforeSuite() throws MalformedURLException {
		ServiceManager.startService();		
	}
	
	@BeforeMethod (alwaysRun = true)
	public void beforeMethod() {
		if(AppiumDriverManager.getDriver() == null) {
		appiumDriverManager.setupAndInvokeDriver(true);
		}
	}
	

	
	/**
	 * Initialize service 
	 */
	static {
        properties = new Properties();
        try (FileInputStream inputStream = new FileInputStream(propertyFilePath)) {
            properties.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("config.properties file not found at " + propertyFilePath);
        }
        
        appiumServerPath = properties.getProperty("appium.server.path");
        apkPath = properties.getProperty("newapk.path");
        deviceName= properties.getProperty("device.name");
        port = Integer.parseInt(System.getProperty("port", "4723"));
        
        ip = System.getProperty("ip")!=null ? System.getProperty("ip") : "127.0.0.1";

        
        //ip = properties.getProperty("ip");
        //port = Integer.parseInt(properties.getProperty("port"));
        
	}
	
	
	@AfterSuite(alwaysRun = true)
	public void AfterSuite() {
		//appiumDriverManager.tearDown();
		ServiceManager.stopService();
	}

}
