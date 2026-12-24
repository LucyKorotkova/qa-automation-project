package com.example.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseMobileTest {
    protected static AndroidDriver driver;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        if (driver == null) {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setPlatformName("Android")
                    .setAutomationName("UiAutomator2")
                    .setUdid("emulator-5554")
                    .setAppPackage("org.wikipedia")
                    .setAppActivity("org.wikipedia.main.MainActivity")
                    .setAppWaitActivity("org.wikipedia.*")
                    .setNoReset(true)
                    .setAutoGrantPermissions(true)
                    .setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(60))
                    .setAdbExecTimeout(Duration.ofSeconds(60));

            driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}