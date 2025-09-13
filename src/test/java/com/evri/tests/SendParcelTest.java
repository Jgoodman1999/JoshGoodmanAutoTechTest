package com.evri.tests;

import com.evri.helpers.SendParcelActions;
import com.evri.helpers.SendParcelVerifications;
import com.evri.hooks.Hooks;
import com.evri.models.ParcelBookingData;
import com.evri.pages.HomePage;
import com.evri.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SendParcelTest extends Hooks {

    private ParcelBookingData testData;

    @BeforeMethod
    public void setUp() {
        testData = TestDataProvider.getParcelBookingData();
    }

    @Test(groups = "requiresLogin", description = "Create send parcel request and verify all summary details")
    public void createSendParcelRequest() {
        Assert.assertTrue(ui.exists(HomePage.SEND_TAB), "Send tab should be present");
        Assert.assertTrue(ui.exists(HomePage.SEND_TAB_ACTIVE), "Send tab should be active");

        new SendParcelActions(driver, ui)
            .fillParcelDetails(testData)
            .selectParcelOptions();

        new SendParcelVerifications(driver, ui)
            .verifyParcelOptionsSelected()
            .verifyDeliveryLocationSection()
            .verifySummaryPostcodes(testData)
            .verifySendingRestrictions()
            .verifyDropoffLocation(testData)
            .verifyParcelDetails(testData)
            .verifyContinueButton()
            .assertAll();
    }
}
