package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

// Mengimplementasikan Page Object Model sesuai Modul Hal 38
// (Tanpa extends BasePage, sesuai permintaanmu)
public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // --- Locators (Khusus Demoblaze) ---
    private By loginMenuLink = By.id("login2"); // Menu "Log in" di navbar
    private By usernameField = By.id("loginusername"); // Input username di modal
    private By passwordField = By.id("loginpassword"); // Input password di modal
    // Tombol Log in di dalam modal (menggunakan onclick attribute biar spesifik)
    private By loginButton = By.xpath("//button[@onclick='logIn()']");
    private By welcomeText = By.id("nameofuser"); // Teks "Welcome [user]"

    // Tambahan: Locator Modal untuk pengecekan (biar tidak error)
    private By modalElement = By.id("logInModal");

    // --- Constructor ---
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Page Actions ---

    // 1. Buka Modal Login (DENGAN PERBAIKAN SMART CHECK)
    public void clickLoginMenu() {
        // Navigasi jika belum di halaman utama
        if (!driver.getCurrentUrl().contains("demoblaze.com")) {
            driver.get("https://www.demoblaze.com/");
        }

        // Coba klik. Jika gagal karena popup sudah terbuka, abaikan errornya.
        try {
            driver.findElement(loginMenuLink).click();
        } catch (Exception e) {
            // Cek apakah error terjadi karena modal sudah terbuka?
            if (isModalOpen()) {
                System.out.println("LOG: Modal sudah terbuka, lanjut ke pengisian data.");
            } else {
                throw e; // Jika error lain, lempar errornya
            }
        }
    }

    // 2. Input Username (Tunggu elemen muncul dulu - Explicit Wait)
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    // 3. Input Password
    public void enterPassword(String password) {
        // Tambahkan wait juga disini agar lebih stabil
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    // 4. Klik Tombol Login
    public void clickLoginBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        driver.findElement(loginButton).click();
    }

    // --- Verifications ---

    // Cek apakah teks "Welcome..." muncul (Tanda login sukses)
    public boolean isWelcomeTextDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeText));
            return driver.findElement(welcomeText).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // --- Helper Methods ---

    // Method gabungan agar file Test kamu (AddToCartTest) tidak error
    public void login(String username, String password) {
        clickLoginMenu();
        enterUsername(username);
        enterPassword(password);
        clickLoginBtn();
    }

    // Helper untuk cek modal terbuka
    private boolean isModalOpen() {
        try {
            WebElement modal = driver.findElement(modalElement);
            return modal.isDisplayed() && modal.getAttribute("class").contains("show");
        } catch (Exception e) {
            return false;
        }
    }
}