package com.evri.pages;

import org.openqa.selenium.By;

public class SendParcelPage {
    public static final By FROM_POSTCODE_INPUT = By.xpath("//*[@id='from-postcode']");
    public static final By TO_POSTCODE_INPUT = By.xpath("//*[@id='to-postcode']");
    public static final By WEIGHT_SELECT = By.id("weight-choice-select");
    public static final By GET_PRICE_BTN = By.xpath("//*[@data-test-id='send-entry-submit']");
    public static final By SIZE_POSTABLE_BTN = By.xpath("//*[@id='postable-size']");
    public static final By SPEED_STANDARD_BTN = By.xpath("//*[@id='standard-speed']");
    public static final By DROPOFF_PARCELSHOP_LOCKER_BTN = By.xpath("//*[@id='parcelshop-method']");
    public static final By PARCEL_DELIVERY_LOCATION = By.xpath("//*[@class='send-card delivery-options-section']");
    public static final By DELIVER_TO_HOME = By.xpath("//*[@id='courier-delivery-option']");
    public static final By SUMMARY_DROPOFF_LOCATION = By.xpath("//*[@data-test-id='summary-dropoff-location']");
    public static final By SUMMARY_POSTCODE_FROM = By.xpath("//*[@data-test-id='summary-postcode-from']");
    public static final By SUMMARY_POSTCODE_TO = By.xpath("//*[@data-test-id='summary-postcode-to']");
    public static final By SUMMARY_SENDING_RESTRICTIONS = By.cssSelector(".summary-content__restrictions-text");
    public static final By SUMMARY_BOLD_VALUES = By.cssSelector(".summary-content__restrictions-text strong");
    public static final By SUMMARY_DROPOFF_TITLE = By.xpath("//h5[contains(normalize-space(),'Nearest drop off location:')]");
    public static final By SUMMARY_DROPOFF_ADDRESS = By.xpath("//*[@data-test-id='summary-dropoff-location']");
    public static final By SUMMARY_PARCEL_PRICE = By.xpath("//*[@data-test-id='parcel-price']");
    public static final By SUMMARY_PARCEL_WEIGHT = By.xpath("//*[@data-test-id='offering-selection-list-weight']");
    public static final By SUMMARY_PARCEL_SIZE = By.xpath("//*[@data-test-id='offering-selection-list-size']");
    public static final By SUMMARY_PARCEL_SPEED = By.xpath("//*[@data-test-id='offering-selection-list-speed']");
    public static final By SUMMARY_PARCEL_DROPOFF = By.xpath("//*[@data-test-id='offering-selection-list-network-entry']");
    public static final By SUMMARY_PARCEL_DELIVERY_OPTION = By.xpath("//*[@data-test-id='offering-selection-list-delivery-option']");
    public static final By CONTINUE_BTN = By.xpath("(//*[@data-test-id='e-button'])[1]");





}
