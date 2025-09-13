package com.evri.helpers;

import com.evri.core.BaseClass;
import com.evri.models.ParcelBookingData;
import com.evri.pages.SendParcelPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class SendParcelVerifications {
    private WebDriver driver;
    private BaseClass ui;
    private SoftAssert softAssert;

    public SendParcelVerifications(WebDriver driver, BaseClass ui) {
        this.driver = driver;
        this.ui = ui;
        this.softAssert = new SoftAssert();
    }

    public SendParcelVerifications verifyParcelOptionsSelected() {
        softAssert.assertTrue(isButtonSelected(SendParcelPage.SIZE_POSTABLE_BTN),
            "Size 'Postable' button should be selected");
        softAssert.assertTrue(isButtonSelected(SendParcelPage.SPEED_STANDARD_BTN),
            "Speed 'Standard' button should be selected");
        softAssert.assertTrue(isButtonSelected(SendParcelPage.DROPOFF_PARCELSHOP_LOCKER_BTN),
            "Dropoff 'Parcelshop/Locker' button should be selected");
        return this;
    }

    public SendParcelVerifications verifyDeliveryLocationSection() {
        softAssert.assertTrue(ui.isVisible(SendParcelPage.PARCEL_DELIVERY_LOCATION),
            "'Parcel delivery location' section should be visible");
        softAssert.assertTrue(isButtonSelected(SendParcelPage.DELIVER_TO_HOME),
            "'Deliver to home' option should be selected by default");
        return this;
    }

    public SendParcelVerifications verifySummaryPostcodes(ParcelBookingData testData) {
        softAssert.assertEquals(ui.text(SendParcelPage.SUMMARY_POSTCODE_FROM),
            testData.getFromPostcode(), "Summary 'from' postcode should match input");
        softAssert.assertEquals(ui.text(SendParcelPage.SUMMARY_POSTCODE_TO),
            testData.getToPostcode(), "Summary 'to' postcode should match input");
        return this;
    }

    public SendParcelVerifications verifySendingRestrictions() {
        String restrictionsText = ui.text(SendParcelPage.SUMMARY_SENDING_RESTRICTIONS);
        softAssert.assertTrue(restrictionsText.contains("120cm"),
            "Restrictions should contain '120cm'");
        softAssert.assertTrue(restrictionsText.contains("245cm"),
            "Restrictions should contain '245cm'");

        List<WebElement> boldElements = driver.findElements(SendParcelPage.SUMMARY_BOLD_VALUES);
        softAssert.assertEquals(boldElements.size(), 2,
            "Expected 2 bold dimension values but found " + boldElements.size());
        return this;
    }

    public SendParcelVerifications verifyDropoffLocation(ParcelBookingData testData) {
        String dropoffLocation = ui.text(SendParcelPage.SUMMARY_DROPOFF_LOCATION);
        softAssert.assertTrue(dropoffLocation.contains(testData.getNearestDropOffLocation()),
            "Dropoff location should contain expected location");

        softAssert.assertTrue(ui.isVisible(SendParcelPage.SUMMARY_DROPOFF_TITLE),
            "'Nearest drop off location' title should be visible");
        softAssert.assertEquals(ui.text(SendParcelPage.SUMMARY_DROPOFF_ADDRESS),
            testData.getNearestDropOffLocation(), "Dropoff address should match expected value");
        return this;
    }

    public SendParcelVerifications verifyParcelDetails(ParcelBookingData testData) {
        softAssert.assertEquals(ui.text(SendParcelPage.SUMMARY_PARCEL_WEIGHT),
            testData.getWeight(), "Parcel weight should match selected value");
        softAssert.assertEquals(ui.text(SendParcelPage.SUMMARY_PARCEL_SIZE),
            testData.getParcelSize(), "Parcel size should match selected value");
        softAssert.assertTrue(ui.text(SendParcelPage.SUMMARY_PARCEL_SPEED)
            .contains(testData.getDeliverySpeed()), "Parcel speed should contain expected delivery speed");
        softAssert.assertTrue(ui.text(SendParcelPage.SUMMARY_PARCEL_DROPOFF)
            .contains("Drop off"), "Parcel dropoff should contain 'Drop off'");
        softAssert.assertTrue(ui.text(SendParcelPage.SUMMARY_PARCEL_DELIVERY_OPTION)
            .contains("Home or business"), "Delivery option should contain 'Home or business'");
        softAssert.assertEquals(ui.text(SendParcelPage.SUMMARY_PARCEL_PRICE),
            testData.getExpectedTotalPrice(), "Parcel price should match expected value");
        return this;
    }

    public SendParcelVerifications verifyContinueButton() {
        softAssert.assertTrue(ui.find(SendParcelPage.CONTINUE_BTN).isEnabled(),
            "'Continue' button should be enabled");
        return this;
    }

    private boolean isButtonSelected(By locator) {
        String classAttribute = ui.find(locator).getAttribute("class");
        return classAttribute != null && classAttribute.contains("e-button-select__button--selected");
    }

    public void assertAll() {
        softAssert.assertAll();
    }
}
