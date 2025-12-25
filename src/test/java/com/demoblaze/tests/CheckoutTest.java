package com.demoblaze.tests;

import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.LoginPage;
import com.demoblaze.pages.ProductPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutProductSuccessfully() {
        // Inisialisasi Page Objects
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ===== 1. LOGIN =====
        // HAPUS: loginPage.openLoginPopup(); (Method ini sudah tidak ada)
        // Cukup panggil login() saja.
        loginPage.login("dwiQA", "qwerty");

        // ===== 2. ADD PRODUCT =====
        // Gunakan navigasi langsung agar lebih cepat & stabil
        driver.get("https://www.demoblaze.com/prod.html?idp_=1");

        productPage.clickAddToCart();

        // Handle Alert
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        // ===== 3. MASUK CART =====
        // Gunakan URL langsung ke Cart untuk menghindari masalah klik menu
        driver.get("https://www.demoblaze.com/cart.html");

        // ===== 4. PLACE ORDER =====
        // Tunggu tombol Place Order muncul dan klik
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Place Order']"))).click();

        // ===== 5. ISI FORM ORDER =====
        // Tunggu Modal muncul (Visibility of Name field)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("Dwi");

        // Isi sisa form
        driver.findElement(By.id("country")).sendKeys("Indonesia");
        driver.findElement(By.id("city")).sendKeys("Jakarta");
        driver.findElement(By.id("card")).sendKeys("123456789");
        driver.findElement(By.id("month")).sendKeys("12");
        driver.findElement(By.id("year")).sendKeys("2026");

        // Scroll sedikit ke bawah (opsional) dan Klik Purchase
        driver.findElement(By.xpath("//button[text()='Purchase']")).click();

        // ===== 6. VALIDASI CHECKOUT =====
        boolean isSuccess = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[text()='Thank you for your purchase!']")
                )
        ).isDisplayed();

        Assert.assertTrue(isSuccess, "Checkout gagal, pesan sukses tidak muncul");

        // Klik OK untuk menutup modal confirm (Best Practice)
        driver.findElement(By.xpath("//button[text()='OK']")).click();
    }
}