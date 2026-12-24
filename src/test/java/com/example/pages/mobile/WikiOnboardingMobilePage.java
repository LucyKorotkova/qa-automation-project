package com.example.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WikiOnboardingMobilePage extends BaseMobilePage {

    public WikiOnboardingMobilePage(AndroidDriver driver) {
        super(driver);
    }

    public void clickSkipIfPresent() {
        try {
            List<WebElement> skipButtons = driver.findElements(AppiumBy.androidUIAutomator(
                    "new UiSelector().textMatches(\"(?i)skip|пропустить\")"));

            if (!skipButtons.isEmpty()) {
                skipButtons.get(0).click();
                return;
            }

            List<WebElement> skipById = driver.findElements(AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button"));
            if (!skipById.isEmpty()) {
                skipById.get(0).click();
            }
        } catch (Exception e) {
        }
    }
}