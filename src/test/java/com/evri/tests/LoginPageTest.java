package com.evri.tests;

import com.evri.config.ConfigReader;
import com.evri.hooks.Hooks;
import com.evri.pages.HomePage;
import com.evri.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends Hooks {

    @Test
    public void emptyCredentialsShowErrors() {
        ui.click(HomePage.LOGIN_BTN_TOP);
        ui.click(LoginPage.LOGIN_MODAL_BTN);
        Assert.assertTrue(ui.isVisible(LoginPage.EMAIL_ERROR), ConfigReader.getString("errorMessages.emailBlank") + " not shown");
        Assert.assertTrue(ui.isVisible(LoginPage.PASSWORD_ERROR), ConfigReader.getString("errorMessages.passwordBlank") + " not shown");
    }

    @Test
    public void loginWithValidCredentials() {
        ui.click(HomePage.LOGIN_BTN_TOP);
        ui.type(LoginPage.EMAIL_FIELD, ConfigReader.getString("credentials.validUser.email"));
        ui.type(LoginPage.PASSWORD_FIELD, ConfigReader.getString("credentials.validUser.password"));
        ui.click(LoginPage.LOGIN_MODAL_BTN);
        Assert.assertTrue(ui.isVisible(LoginPage.USER_ACCOUNT_BUTTON), "Login failed with valid credentials");
        String greeting = ui.text(LoginPage.USER_ACCOUNT_GREETING);
        Assert.assertEquals(greeting, "Hello, Evri");
    }


}
