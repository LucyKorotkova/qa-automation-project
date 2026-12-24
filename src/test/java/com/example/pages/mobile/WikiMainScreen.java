package com.example.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikiMainScreen {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By searchContainer = By.id("org.wikipedia:id/search_container");
    private final By searchInput = By.id("org.wikipedia:id/search_src_text");
    private final By firstSearchResult = By.xpath("(//android.widget.TextView[@resource-id='org.wikipedia:id/page_list_item_title'])[1]");
    private final By exploreTab = By.id("org.wikipedia:id/nav_tab_explore");

    public WikiMainScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isExploreTabDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(exploreTab)).isDisplayed();
    }

    public void searchArticle(String text) {
        wait.until(ExpectedConditions.elementToBeClickable(searchContainer)).click();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.sendKeys(text);
    }

    public WikiArticleScreen clickFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(firstSearchResult)).click();
        return new WikiArticleScreen(driver);
    }
}