package com.evri.models;

public class ParcelBookingData {
    private String fromPostcode;
    private String toPostcode;
    private String weight;
    private String parcelSize;
    private String deliverySpeed;
    private String expectedTotalPrice;
    private String nearestDropOffLocation;

    public String getFromPostcode() { return fromPostcode; }
    public String getToPostcode() { return toPostcode; }
    public String getWeight() { return weight; }
    public String getParcelSize() { return parcelSize; }
    public String getDeliverySpeed() { return deliverySpeed; }
    public String getExpectedTotalPrice() { return expectedTotalPrice; }
    public String getNearestDropOffLocation() { return nearestDropOffLocation; }

    public static class Builder {
        private final ParcelBookingData instance;

        public Builder() {
            this.instance = new ParcelBookingData();
        }

        public Builder fromPostcode(String value) {
            instance.fromPostcode = value;
            return this;
        }

        public Builder toPostcode(String value) {
            instance.toPostcode = value;
            return this;
        }

        public Builder weight(String value) {
            instance.weight = value;
            return this;
        }

        public Builder parcelSize(String value) {
            instance.parcelSize = value;
            return this;
        }

        public Builder deliverySpeed(String value) {
            instance.deliverySpeed = value;
            return this;
        }

        public Builder expectedTotalPrice(String value) {
            instance.expectedTotalPrice = value;
            return this;
        }

        public Builder nearestDropOffLocation(String value) {
            instance.nearestDropOffLocation = value;
            return this;
        }

        public ParcelBookingData build() {
            return instance;
        }
    }
}
