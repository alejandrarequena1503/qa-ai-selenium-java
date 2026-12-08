package com.qaaiselenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class InventoryPage {
    private static final By HEADING = By.cssSelector("[data-test='title']");
    private static final By PRODUCT_NAMES = By.cssSelector("[data-test='inventory-item-name']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public InventoryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String awaitUrl(String expectedUrl) {
        wait.withMessage("Se esperaba la URL del inventario " + expectedUrl)
                .until(ExpectedConditions.urlToBe(expectedUrl));
        return driver.getCurrentUrl();
    }

    public String headingText() {
        return wait.withMessage("Se esperaba un encabezado visible en el inventario")
                .until(ExpectedConditions.visibilityOfElementLocated(HEADING))
                .getText();
    }

    public boolean isProductVisible(String productName) {
        return wait.withMessage("Se esperaba el producto visible " + productName)
                .until(ExpectedConditions.refreshed(currentDriver -> currentDriver.findElements(PRODUCT_NAMES)
                        .stream()
                        .anyMatch(product -> product.isDisplayed() && productName.equals(product.getText()))));
    }
}
