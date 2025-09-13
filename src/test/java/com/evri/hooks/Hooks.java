package com.evri.hooks;

import com.evri.config.ConfigReader;
import com.evri.core.BaseClass;
import com.evri.core.DriverFactory;
import com.evri.pages.CookieBanner;
import com.evri.pages.HomePage;
import com.evri.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class Hooks {
    protected WebDriver driver;
    protected BaseClass ui;
    protected String baseUrl;

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        driver = DriverFactory.initDriver();
        ui = new BaseClass(driver, ConfigReader.getInt("browser.timeouts.explicitWait"));
        baseUrl = ConfigReader.getString("application.baseUrl");

        ui.openUrl(baseUrl);
        acceptCookiesIfPresent();

        if (isLoginRequired(method)) {
            performLogin();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    private boolean isLoginRequired(Method method) {
        Test t = method.getAnnotation(Test.class);
        if (t == null) return false;
        for (String g : t.groups()) {
            if ("requiresLogin".equals(g)) return true;
        }
        return false;
    }

    private void performLogin() {
        if (!ui.exists(LoginPage.EMAIL_FIELD)) {
            ui.click(HomePage.LOGIN_BTN_TOP);
        }
        ui.type(LoginPage.EMAIL_FIELD, ConfigReader.getString("credentials.validUser.email"));
        ui.type(LoginPage.PASSWORD_FIELD, ConfigReader.getString("credentials.validUser.password"));
        ui.click(LoginPage.LOGIN_MODAL_BTN);
    }

    private void acceptCookiesIfPresent() {
        if (ui.exists(CookieBanner.ACCEPT_BUTTON)) {
            ui.click(CookieBanner.ACCEPT_BUTTON);
        }
    }
}
