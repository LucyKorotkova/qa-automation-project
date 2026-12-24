package com.example.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WikiSearchMobilePage extends BaseMobilePage {

    private final By searchInput = By.xpath(
            "//*[contains(@resource-id, 'search_src_text') " +
                    "or contains(@class, 'AutoCompleteTextView') " +
                    "or contains(@class, 'EditText') " +
                    "or contains(@text, 'Search Wikipedia')]"
    );

    private final By searchResultItem = By.xpath(
            "(//android.widget.TextView[contains(@text, 'Java') or contains(@resource-id, 'page_list_item_title')])[1]"
    );

    public WikiSearchMobilePage(AndroidDriver driver) {
        super(driver);
    }

    public WikiSearchMobilePage enterSearchQuery(String query) {
        try {
            WebElement input = wait.until(d -> {
                List<WebElement> elements = d.findElements(searchInput);
                return elements.isEmpty() ? null : elements.get(0);
            });
            input.click();
            try {
                input.clear();
            } catch (Exception ignored) {}
            input.sendKeys(query);
        } catch (Exception e) {
            WebElement input = driver.findElement(searchInput);
            input.sendKeys(query);
        }
        return this;
    }

    public String getFirstResultText() {
        return getText(searchResultItem);
    }

    public String getFirstResultTitle() {
        return getFirstResultText();
    }

    public WikiArticleMobilePage clickFirstResult() {
        click(searchResultItem);
        return new WikiArticleMobilePage(driver);
    }
}