package com.example.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikiMainWebPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By searchInput = By.name("search");
    private final By searchButton = By.xpath("//button[contains(@class,'search-form__button') or text()='Найти']");
    private final By logo = By.className("mw-logo-icon");
    private final By randomPageLink = By.id("n-randompage");
    private final By englishLangLink = By.xpath("//a[@lang='en' and contains(@class, 'interlanguage-link-target')]");

    public WikiMainWebPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://ru.wikipedia.org/");
    }

    public boolean isLogoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logo)).isDisplayed();
    }

    public void enterSearchQuery(String query) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).clear();
        driver.findElement(searchInput).sendKeys(query);
    }

    public WikiArticleWebPage submitSearch() {
        driver.findElement(searchInput).submit();
        return new WikiArticleWebPage(driver);
    }

    public WikiArticleWebPage clickRandomPage() {
        wait.until(ExpectedConditions.elementToBeClickable(randomPageLink)).click();
        return new WikiArticleWebPage(driver);
    }

    public void switchToEnglish() {
        wait.until(ExpectedConditions.elementToBeClickable(englishLangLink)).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}