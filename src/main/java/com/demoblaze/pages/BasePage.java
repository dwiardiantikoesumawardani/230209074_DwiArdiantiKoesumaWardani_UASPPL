package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory; // Import Wajib untuk PageFactory
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Waktu tunggu 20 detik

        // --- PERBAIKAN PENTING ---
        // Baris ini WAJIB ada agar anotasi @FindBy di page lain (CartPage, dll) bisa jalan.
        // Sesuai Modul Praktikum Hal. 49
        PageFactory.initElements(driver, this);
    }

    // --- HELPER METHODS ---

    // Method mencari elemen dengan 'By' locator (Explicit Wait)
    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Method CLICK yang menerima WebElement (Untuk PageFactory)
    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    // Method CLICK yang menerima By Locator
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    // Method ENTERTEXT yang menerima WebElement (Untuk PageFactory)
    protected void enterText(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    // Method ENTERTEXT yang menerima By Locator
    protected void enterText(By locator, String text) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(text);
    }

    // Method GETTEXT
    protected String getText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }
}