package sd;

import java.io.File;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class ServiceManager {

	private static AppiumDriverLocalService service =null;
	
	private ServiceManager() {}
		
	public static void startService() {
		if(service == null) {
			service = new AppiumServiceBuilder().withAppiumJS(new File(GenericWrapper.appiumServerPath))
					.withIPAddress(GenericWrapper.ip).usingPort(GenericWrapper.port).build();
		}
		service.start();
	}
	
	public static void stopService() {
		if(service != null && service.isRunning()) {
		//service.stop();
		}
	}
	
	
}
