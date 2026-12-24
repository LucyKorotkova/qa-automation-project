package com.example.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class WikiWelcomeScreen {
    private final AndroidDriver driver;

    private final By skipButton = By.id("org.wikipedia:id/fragment_onboarding_skip_button");

    public WikiWelcomeScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    public void clickSkipIfPresent() {
        try {
            driver.findElement(skipButton).click();
        } catch (Exception ignored) {
        }
    }
}