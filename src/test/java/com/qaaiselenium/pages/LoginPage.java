package com.qaaiselenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class LoginPage {
    private static final String URL = "https://www.saucedemo.com/";
    private static final By USERNAME = By.id("user-name");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME));
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD));
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));
    }

    public void enterCredentials(String username, String password) {
        var usernameInput = wait.until(ExpectedConditions.elementToBeClickable(USERNAME));
        usernameInput.clear();
        usernameInput.sendKeys(username);

        var passwordInput = wait.until(ExpectedConditions.elementToBeClickable(PASSWORD));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public String usernameValue() {
        return driver.findElement(USERNAME).getDomProperty("value");
    }

    public boolean isPasswordEnteredAndMasked(String expectedPassword) {
        var passwordInput = driver.findElement(PASSWORD);
        return expectedPassword.equals(passwordInput.getDomProperty("value"))
                && "password".equals(passwordInput.getDomProperty("type"));
    }

    public InventoryPage submit() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON)).click();
        return new InventoryPage(driver, wait);
    }
}
