package com.evri.utils;

import com.evri.config.ConfigReader;
import com.evri.models.ParcelBookingData;

public class TestDataProvider {

    public static ParcelBookingData getParcelBookingData() {
        return new ParcelBookingData.Builder()
            .fromPostcode(ConfigReader.getString("testData.parcelBooking.fromPostcode"))
            .toPostcode(ConfigReader.getString("testData.parcelBooking.toPostcode"))
            .weight(ConfigReader.getString("testData.parcelBooking.weight"))
            .parcelSize(ConfigReader.getString("testData.parcelBooking.parcelSize"))
            .deliverySpeed(ConfigReader.getString("testData.parcelBooking.deliverySpeed"))
            .expectedTotalPrice(ConfigReader.getString("testData.parcelBooking.expectedTotalPrice"))
            .nearestDropOffLocation(ConfigReader.getString("expectedSummaryValues.nearestDropOffLocation"))
            .build();
    }
}
