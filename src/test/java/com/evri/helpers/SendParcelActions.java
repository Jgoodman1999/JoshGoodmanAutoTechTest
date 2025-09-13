package com.evri.helpers;

import com.evri.core.BaseClass;
import com.evri.models.ParcelBookingData;
import com.evri.pages.SendParcelPage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class SendParcelActions {
    private BaseClass ui;

    public SendParcelActions(WebDriver driver, BaseClass ui) {
        this.ui = ui;
    }

    public SendParcelActions fillParcelDetails(ParcelBookingData testData) {
        ui.type(SendParcelPage.FROM_POSTCODE_INPUT, testData.getFromPostcode());
        ui.type(SendParcelPage.TO_POSTCODE_INPUT, testData.getToPostcode());

        ui.click(SendParcelPage.WEIGHT_SELECT);
        ui.find(SendParcelPage.WEIGHT_SELECT).sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

        ui.click(SendParcelPage.GET_PRICE_BTN);
        return this;
    }

    public SendParcelActions selectParcelOptions() {
        ui.click(SendParcelPage.SIZE_POSTABLE_BTN);
        ui.click(SendParcelPage.SPEED_STANDARD_BTN);
        ui.click(SendParcelPage.DROPOFF_PARCELSHOP_LOCKER_BTN);
        return this;
    }
}
