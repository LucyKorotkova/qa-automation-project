package com.example.tests.web;

import com.example.base.BaseWebTest;
import com.example.pages.web.WikiArticleWebPage;
import com.example.pages.web.WikiMainWebPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class WikipediaWebTests extends BaseWebTest {

    @Test(description = "Сценарий 1: Проверка отображения логотипа")
    public void testLogoDisplay() {
        WikiMainWebPage mainPage = new WikiMainWebPage(driver);
        mainPage.open();
        Assert.assertTrue(mainPage.isLogoDisplayed(), "Логотип Wikipedia не отображается на главной странице!");
    }

    @Test(description = "Сценарий 2: Поиск статьи и проверка заголовка")
    public void testSearchArticle() {
        WikiMainWebPage mainPage = new WikiMainWebPage(driver);
        mainPage.open();
        mainPage.enterSearchQuery("Java");
        WikiArticleWebPage articlePage = mainPage.submitSearch();

        Assert.assertTrue(articlePage.isHeadingDisplayed(), "Заголовок статьи не отобразился");
        Assert.assertTrue(articlePage.getHeadingText().toLowerCase().contains("java"),
                "Текст заголовка не содержит искомое слово 'Java'!");
    }

    @Test(description = "Сценарий 3: Навигация на случайную статью")
    public void testRandomArticleNavigation() {
        driver.get("https://ru.wikipedia.org/wiki/Служебная:Случайная_страница");
        WebElement heading = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));

        Assert.assertTrue(heading.isDisplayed(), "Заголовок случайной статьи должен отображаться");
    }

    @Test(description = "Сценарий 4: Переключение языка интерфейса")
    public void testSwitchLanguage() {
        driver.get("https://www.wikipedia.org");

        WebElement englishLink = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(By.id("js-link-box-en")));
        englishLink.click();

        Assert.assertTrue(driver.getCurrentUrl().contains("en.wikipedia.org"),
                "URL должен содержать en.wikipedia.org");
    }
}