package com.example.tests.mobile;

import com.example.pages.mobile.WikiArticleMobilePage;
import com.example.pages.mobile.WikiMainMobilePage;
import com.example.pages.mobile.WikiSearchMobilePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaMobileTests extends BaseMobileTest {

    @Test(priority = 1, description = "Сценарий 1: Отображение главного экрана и строки поиска")
    public void testMainFeedDisplay() {
        WikiMainMobilePage mainPage = new WikiMainMobilePage(driver);
        Assert.assertTrue(mainPage.isMainFeedDisplayed(), "Главный экран или вкладка поиска должны отображаться");
    }

    @Test(priority = 2, description = "Сценарий 2: Поиск статьи и проверка результатов")
    public void testSearchArticle() {
        WikiMainMobilePage mainPage = new WikiMainMobilePage(driver);
        WikiSearchMobilePage searchPage = mainPage.clickSearch();
        searchPage.enterSearchQuery("Java");

        String result = searchPage.getFirstResultText();
        Assert.assertNotNull(result, "Результат поиска не должен быть пустым");
        Assert.assertTrue(result.toLowerCase().contains("java"), "Результат должен содержать ключевое слово 'Java'");
    }

    @Test(priority = 3, description = "Сценарий 3: Открытие найденной статьи")
    public void testOpenArticle() {
        WikiSearchMobilePage searchPage = new WikiSearchMobilePage(driver);
        WikiArticleMobilePage articlePage = searchPage.clickFirstResult();
        Assert.assertTrue(articlePage.isArticleLoaded(), "Статья должна успешно загрузиться");
    }

    @Test(priority = 4, description = "Сценарий 4: Скролл внутри открытой статьи")
    public void testScrollArticle() {
        WikiArticleMobilePage articlePage = new WikiArticleMobilePage(driver);
        articlePage.scrollArticle();
        Assert.assertTrue(articlePage.isArticleLoaded(), "После скролла страница остается активной");
    }
}