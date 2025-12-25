package com.demoblaze.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;

public class DemoblazeLoginTest extends BaseTest { // PENTING: Harus extends BaseTest

    @Test
    public void testOpenDemoblaze() {
        test.log(Status.INFO, "Navigasi ke halaman Demoblaze");
        driver.get("https://www.demoblaze.com/");

        String title = driver.getTitle();
        test.log(Status.INFO, "Judul halaman didapat: " + title);

        Assert.assertTrue(title.contains("STORE"), "Judul halaman harus mengandung kata STORE");
        test.log(Status.PASS, "Validasi Judul Berhasil");
    }
}