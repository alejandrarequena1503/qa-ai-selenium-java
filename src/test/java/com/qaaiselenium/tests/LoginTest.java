package com.qaaiselenium.tests;

import com.qaaiselenium.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginTest {
    private static final String USERNAME = "standard_user";
    private static final String PASSWORD = "secret_sauce";
    private static final String INVENTORY_URL = "https://www.saucedemo.com/inventory.html";
    private static final Duration WAIT_TIMEOUT = Duration.ofSeconds(10);

    private static final Path SCREENSHOT_DIRECTORY = Path.of("target", "screenshots");
    private static final DateTimeFormatter SCREENSHOT_TIMESTAMP =
            DateTimeFormatter.ofPattern("uuuuMMdd-HHmmss-SSSSSSSSS");

    private ChromeDriver driver;

    @BeforeEach
    void openChrome() {
        driver = new ChromeDriver();
    }

    @AfterEach
    void closeChrome() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("CP-01 | QASD-2 | CA-01 · Inicio de sesión con credenciales válidas")
    void logsInWithValidCredentials() {
        LocalDateTime executionTime = LocalDateTime.now();
        boolean passed = false;
        try {
            verifyValidLogin();
            passed = true;
        } finally {
            captureEvidence(passed ? "PASSED" : "FAILED", executionTime);
        }
    }

    private void verifyValidLogin() {
        var login = new LoginPage(driver, new WebDriverWait(driver, WAIT_TIMEOUT));
        login.open();
        login.enterCredentials(USERNAME, PASSWORD);

        assertEquals(USERNAME, login.usernameValue(), "Username debe mostrar el usuario ingresado");
        assertTrue(login.isPasswordEnteredAndMasked(PASSWORD),
                "Password debe contener el valor ingresado en un campo enmascarado");

        var inventory = login.submit();

        assertEquals(INVENTORY_URL, inventory.awaitUrl(INVENTORY_URL), "URL del inventario");
        assertEquals("Products", inventory.headingText(), "Encabezado del inventario");
        assertTrue(inventory.isProductVisible("Sauce Labs Backpack"),
                "Sauce Labs Backpack debe estar visible en el inventario");
    }

    private void captureEvidence(String result, LocalDateTime executionTime) {
        if (driver == null || driver.getSessionId() == null) {
            return;
        }

        try {
            TakesScreenshot screenshotSource = driver;
            byte[] screenshot = screenshotSource.getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(SCREENSHOT_DIRECTORY);
            String filename = "CP-01_QASD-2_" + result + "_"
                    + executionTime.format(SCREENSHOT_TIMESTAMP) + ".png";
            Files.write(SCREENSHOT_DIRECTORY.resolve(filename), screenshot);
        } catch (IOException | RuntimeException exception) {
            System.err.println("No se pudo guardar la captura " + result + " de CP-01 (QASD-2): "
                    + exception.getMessage());
        }
    }
}
