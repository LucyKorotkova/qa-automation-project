package com.example.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class WikiArticleMobilePage extends BaseMobilePage {

    private final By articleContent = By.xpath(
            "//android.webkit.WebView " +
                    "| //android.widget.ScrollView " +
                    "| //*[contains(@resource-id, 'page_web_view')] " +
                    "| //*[contains(@resource-id, 'page_toolbar')] " +
                    "| //android.widget.TextView[contains(@text, 'Java')]"
    );

    public WikiArticleMobilePage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isArticleLoaded() {
        return isDisplayed(articleContent);
    }

    public boolean isArticleDisplayed() {
        return isArticleLoaded();
    }

    public WikiArticleMobilePage scrollArticle() {
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
            ));
        } catch (Exception ignored) {}
        return this;
    }

    public void scrollDown() {
        scrollArticle();
    }
}