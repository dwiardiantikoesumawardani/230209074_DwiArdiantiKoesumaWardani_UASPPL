package com.demoblaze.tests;

import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.LoginPage;
import com.demoblaze.pages.ProductPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCartSuccessfully() {
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver); // Inisialisasi di awal agar rapi

        // --- PERBAIKAN DI SINI ---
        // HAPUS baris 'loginPage.openLoginPopup();'
        // Cukup panggil login() saja, karena method ini sudah otomatis membuka popup & login.
        loginPage.login("dwiQA", "qwerty");

        // 2. Navigasi ke Halaman Produk (Samsung galaxy s6)
        // Gunakan driver.get() langsung agar lebih aman jika HomePage belum lengkap
        driver.get("https://www.demoblaze.com/prod.html?idp_=1");

        // 3. Klik Add to Cart
        productPage.clickAddToCart();

        // 4. Handle Alert (Pop-up "Product added")
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        // 5. Validasi Pesan Alert
        String alertText = alert.getText();
        Assert.assertTrue(
                alertText.contains("Product added"),
                "Gagal! Pesan alert tidak sesuai. Actual: " + alertText
        );

        // 6. Tutup Alert
        alert.accept();
    }
}