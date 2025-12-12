package org.rahulshettyacademy.pageObejcts.android;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.rahulshettyacademy.utils.AndroidActions;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CartPage extends AndroidActions {

	AndroidDriver driver;

	public CartPage(AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this); //

	}

	// Locators------------------------------------------------------------------------------------------

	@AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
	private List<WebElement> prodList;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
	private WebElement totalAmmount;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
	private WebElement terms;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/alertTitle")
	private WebElement checkAlert;

	@AndroidFindBy(id = "android:id/button1")
	private WebElement acceptBtn;

	@AndroidFindBy(className = "android.widget.CheckBox")
	private WebElement checkBox;

	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
	private WebElement proceedBtn;

	// Methods---------------------------------------------------------------------------------------------

	public List<WebElement> getProductList() {
		return prodList;
	}

	public double getProdSum() {
		int count = prodList.size();
		double totalsum = 0;
		for (int i = 0; i < count; i++) {

			String amount = prodList.get(i).getText();
			Double price = Double.parseDouble(amount.substring(1));
			totalsum = totalsum + price;
		}
		return totalsum;
	}

	public Double gettotalAmountDisplayed() {

		return getFormattedAmount(totalAmmount.getText());
	}

	public void acceptTermsandConditions() {

		longPressAction(terms);
		acceptBtn.click();

	}

	public Double getFormattedAmount(String amount) {

		Double price = Double.parseDouble(amount.substring(1));
		return price;
	}

	public void clickCheckBox() {

		checkBox.click();

	}

	public void submitOrder() throws InterruptedException {

		proceedBtn.click();
		Thread.sleep(3000);

	}
	public void setActivity() {
	Activity activity = new Activity("com.androidsample.generalstore",
			"com.androidsample.generalstore.MainActivity");

	((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of("intent",
			"com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"));
	}

}
