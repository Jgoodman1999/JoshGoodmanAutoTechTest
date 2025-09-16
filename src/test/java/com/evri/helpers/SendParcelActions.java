package com.evri.helpers;

import com.evri.core.BaseClass;
import com.evri.models.ParcelBookingData;
import com.evri.pages.SendParcelPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.JavascriptExecutor;

public class SendParcelActions {
    private final BaseClass ui;
    private final WebDriver driver;

    public SendParcelActions(WebDriver driver, BaseClass ui) {
        this.ui = ui;
        this.driver = driver;
    }

    public SendParcelActions fillParcelDetails(ParcelBookingData testData) {
        ui.type(SendParcelPage.FROM_POSTCODE_INPUT, testData.getFromPostcode());
        ui.type(SendParcelPage.TO_POSTCODE_INPUT, testData.getToPostcode());

        String weight = "Under 1kg";
        Select weightDropdown = new Select(ui.find(SendParcelPage.WEIGHT_SELECT));
        weightDropdown.selectByVisibleText(weight);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "const el = arguments[0]; " +
            "el.value = arguments[1]; " +
            "el.dispatchEvent(new Event('input', { bubbles: true })); " +
            "el.dispatchEvent(new Event('change', { bubbles: true }));",
            ui.find(SendParcelPage.WEIGHT_SELECT),
            weight
        );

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
