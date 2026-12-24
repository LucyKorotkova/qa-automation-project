package com.example.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikiArticleScreen {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By articleTitle = By.xpath("//android.widget.TextView[contains(@text, 'Appium') or @resource-id='org.wikipedia:id/view_wiki_error_text']");

    public WikiArticleScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isArticleLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(articleTitle)).isDisplayed();
    }

    public void scrollToText(String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"" + text + "\"))"
        ));
    }
}