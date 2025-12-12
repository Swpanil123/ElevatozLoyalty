package org.rahulshettyacademy.testUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.rahulshettyacademy.pageObejcts.android.FormPage;
import org.rahulshettyacademy.utils.AppiumUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AndroidBasetest extends AppiumUtils {

	public AndroidDriver driver; // Global level declared because in both the methods we have driver & Service
									// instead of writing everywhere will declared outside method
	public AppiumDriverLocalService service;
	public FormPage form;

	@BeforeClass(alwaysRun=true)
	public void ConfigureAppium() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/java/org/rahulshettyacademy/resources/data.properties");
		prop.load(fis);
		String ipAddress = prop.getProperty("ipAddress");
		String port = prop.getProperty("port");

		service = startAppiumServer(ipAddress, Integer.parseInt(port));

		// Uiautomator Class will communicate

		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(prop.getProperty("AndroidDeviceNames"));
		options.setChromedriverExecutable(
				"C:/Users/User/Drivers/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		options.setApp(System.getProperty("user.dir") + "/src/test/java/org/rahulshettyacademy/resources/General-Store.apk");

		// Android Driver

		driver = new AndroidDriver(service.getUrl(), options);

		// Global level wait

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		form = new FormPage(driver);

	}

	@AfterClass(alwaysRun=true)
	public void tearDown() {

		driver.quit();
		service.stop();
	}

}
