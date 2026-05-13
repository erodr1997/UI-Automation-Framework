package com.ui.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected JavascriptExecutor js;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
    }

    protected WebElement waitForVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            throw new AssertionError("Element not visible: " + locator, e);
        }
    }

    protected WebElement waitForClickable(By locator) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            throw new AssertionError("Element not clickable: " + locator, e);
        }
    }

    protected void click(By locator) {
        try {
            waitForClickable(locator).click();
        } catch (ElementClickInterceptedException e) {
            scrollIntoView(locator);
            waitForClickable(locator).click();
        } catch (WebDriverException e) {
            throw new AssertionError("Click failed on: " + locator, e);
        }
    }

    protected void type(By locator, String text) {
        try {
            WebElement element = waitForVisible(locator);
            element.clear();
            element.sendKeys(text);
        } catch (WebDriverException e) {
            throw new AssertionError("Type failed on: " + locator, e);
        }
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (AssertionError e) {
            return false;
        }
    }

    protected void scrollDown(int pixels) {
        js.executeScript("window.scrollBy(0, arguments[0]);", pixels);
    }

    protected void scrollUp(int pixels) {
        js.executeScript("window.scrollBy(0, -arguments[0]);", pixels);
    }

    protected void scrollIntoView(By locator) {
        WebElement element = waitForVisible(locator);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    protected void jsClick(By locator) {
        WebElement element = waitForClickable(locator);
        js.executeScript("arguments[0].click();", element);
    }

    protected void mouseHover(By locator) {
        WebElement element = waitForVisible(locator);
        actions.moveToElement(element).perform();
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }
}