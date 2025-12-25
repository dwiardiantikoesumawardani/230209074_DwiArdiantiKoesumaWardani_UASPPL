package com.demoblaze.tests;

import com.demoblaze.pages.LoginPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    // =========================
    // POSITIVE TEST CASE
    // =========================
    @Test
    public void loginWithValidCredential() {
        LoginPage loginPage = new LoginPage(driver);

        // 1. HAPUS: loginPage.openLoginPopup();
        // Cukup panggil login() saja, dia otomatis buka popup.
        loginPage.login("dwiQA", "qwerty");

        // 2. Gunakan method verifikasi dari LoginPage yang baru
        boolean isWelcomeMuncul = loginPage.isWelcomeTextDisplayed();

        Assert.assertTrue(
                isWelcomeMuncul,
                "Login gagal, teks 'Welcome [user]' tidak muncul di pojok kanan atas."
        );
    }

    // =========================
    // NEGATIVE TEST CASE
    // =========================
    @Test
    public void loginWithInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);

        // 1. HAPUS: loginPage.openLoginPopup();
        // Login dengan password salah
        loginPage.login("dwiQA", "passwordSalah123");

        // 2. Handle Alert dengan WAIT (Lebih Stabil)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Tunggu sampai alert benar-benar muncul
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            String alertText = alert.getText();
            System.out.println("Pesan Alert: " + alertText);

            // Validasi pesan error
            Assert.assertTrue(
                    alertText.contains("Wrong password") || alertText.contains("User does not exist"),
                    "Pesan alert tidak sesuai. Actual: " + alertText
            );

            alert.accept(); // Tutup alert

        } catch (Exception e) {
            Assert.fail("Alert tidak muncul setelah login gagal! Error: " + e.getMessage());
        }
    }
}