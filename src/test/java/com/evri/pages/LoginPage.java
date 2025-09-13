package com.evri.pages;

import org.openqa.selenium.By;

public class LoginPage {
    public static final By EMAIL_FIELD = By.cssSelector("input[type='email'], input[name='email']");
    public static final By PASSWORD_FIELD = By.cssSelector("input[type='password'], input[name='password']");
    public static final By LOGIN_MODAL_BTN = By.cssSelector("button[type='submit'], button[data-testid='login-submit']");
    public static final By EMAIL_ERROR = By.xpath("//*[contains(text(),\"Email can't be blank\")]");
    public static final By PASSWORD_ERROR = By.xpath("//*[contains(text(),\"Password can't be blank\")]");
    public static final By USER_ACCOUNT_BUTTON = By.xpath("//*[@data-test-id='user-account-link']");
    public static final By USER_ACCOUNT_GREETING = By.xpath("//*[@data-test-id='user-logged-in-greeting']");

}
