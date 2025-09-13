package com.evri.pages;

import org.openqa.selenium.By;

public class HomePage {
    public static final By LOGIN_BTN_TOP = By.xpath("//*[@data-test-id='login-button-top']");
    public static final By SEND_FORM = By.xpath("//*[@id='from-postcode']");
    public static final By SEND_TAB = By.xpath("//*[@data-gtm-track='select-Send tab']");
    public static final By SEND_TAB_ACTIVE = By.xpath("//*[@data-gtm-track='select-Send tab' and contains(@class,'tab-active')]");
}
