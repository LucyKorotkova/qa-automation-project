package com.example.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class WikiMainMobilePage extends BaseMobilePage {

    private final By feedElement = By.xpath(
            "//*[contains(@text, 'Featured article') " +
                    "or contains(@text, 'WIKIPEDIA') " +
                    "or contains(@text, 'Community') " +
                    "or contains(@resource-id, 'nav_tab_home')]"
    );

    private final By searchTab = By.xpath(
            "//*[@text='Search' " +
                    "or @content-desc='Search' " +
                    "or contains(@resource-id, 'nav_tab_search')]"
    );

    public WikiMainMobilePage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isMainFeedDisplayed() {
        return isDisplayed(feedElement) || isDisplayed(searchTab);
    }

    public boolean isFeedDisplayed() {
        return isMainFeedDisplayed();
    }

    public WikiSearchMobilePage clickSearch() {
        click(searchTab);
        return new WikiSearchMobilePage(driver);
    }
}