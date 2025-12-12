package org.rahulshettyacademy.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.rahulshettyacademy.pageObejcts.android.CartPage;
import org.rahulshettyacademy.pageObejcts.android.FormPage;
import org.rahulshettyacademy.pageObejcts.android.ProductCatalogue;
import org.rahulshettyacademy.testUtils.AndroidBasetest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class eCommercePayment_HybridAppTest extends AndroidBasetest {

	@Test(dataProvider = "getData", groups = { "Smoke" })
	public void AddToCartHybridApp(String name, String gender, String country) throws InterruptedException {

		// Form Page
		// Tests--------------------------------------------------------------------------------------

		form.setNameField(name);
		form.setGender(gender);
		form.setCountrySelection(country);
		ProductCatalogue prodcat = form.clickOnBtn();

		// Product Catalogue page
		// Test-----------------------------------------------------------------------------

		prodcat.addItemToCart(0);
		prodcat.addItemToCart(0);
		CartPage cart = prodcat.goToCartPage();

		// Cart Page
		// Tests------------------------------------------------------------------------
		double totalsum = cart.getProdSum();
		double displayFormattedSum = cart.gettotalAmountDisplayed();

		cart.acceptTermsandConditions();
		cart.submitOrder();
		Thread.sleep(2000);

	}

	@BeforeMethod(alwaysRun = true)
	public void preSetup() {

		form.setActivity();

	}

	@DataProvider
	public Object[][] getData() throws IOException {

		// Get the json file
		// List<HashMap<String, String>> data=
		// getJsonData(System.getProperty("user.dir")+"src/test/java/org/rahulashettyacademy/testData/eCommerce.json");

		return new Object[][] { { "Rahul Shetty", "female", "Argentina" }, { "Swapnil Gadekar", "male", "Argentina" } };

	}

}
