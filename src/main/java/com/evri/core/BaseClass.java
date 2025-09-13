package com.evri.core;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BaseClass {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public BaseClass(WebDriver driver, int explicitWaitSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWaitSeconds));
        this.actions = new Actions(driver);
    }

    public void openUrl(String url) {
        driver.get(url);
    }

    public WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    
    public void selectByVisibleText(By selectLocator, String visibleText) {
        new Select(find(selectLocator)).selectByVisibleText(visibleText);
    }

    public void waitUntilClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void type(By locator, String text) {
        WebElement e = find(locator);
        e.clear();
        e.sendKeys(text);
    }

    public String text(By locator) {
        return find(locator).getText().trim();
    }

    public boolean isVisible(By locator) {
        try {
            return find(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean exists(By locator) {
        return driver.findElements(locator).size() > 0;
    }

    public boolean isSelected(By locator) {
        WebElement e = find(locator);
        String aria = e.getAttribute("aria-pressed");
        return aria != null ? aria.equalsIgnoreCase("true") : e.isSelected();
    }
}
