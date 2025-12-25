package com.demoblaze.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.demoblaze.utils.ExtentReportManager; // Pastikan import ini benar
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;

    @BeforeSuite
    public void setUpSuite() {
        // Lokasi file report akan disimpan di folder test-output
        extent = ExtentReportManager.createInstance("test-output/ExtentReport.html");
    }

    @BeforeMethod
    public void setUp(Method method) {
        // Setup WebDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Membuat entry test baru di report sesuai nama method
        test = extent.createTest(method.getName());
        test.log(Status.INFO, "Test Started: " + method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // Cek status test (Pass/Fail) dan catat ke report
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            // Di sini kamu bisa tambahkan kode Screenshot jika mau (Sesuai modul hal 46)
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        } else {
            test.log(Status.PASS, "Test Passed");
        }

        // Tutup browser
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void tearDownSuite() {
        // Wajib dipanggil untuk generate file HTML
        if (extent != null) {
            extent.flush();
        }
    }
}
