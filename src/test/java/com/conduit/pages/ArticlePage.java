package com.conduit.pages;

import com.conduit.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ArticlePage {
    private WebDriver driver;
    private WaitUtil wait;

    private By favoriteButton = By.cssSelector("button.btn.btn-sm.btn-outline-primary"); // or active state
    private By favoritesCount = By.cssSelector("button.btn.btn-sm.btn-outline-primary > i + span, button.btn.btn-sm.btn-primary > i + span");

    public ArticlePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 15);
    }

    public int getFavoritesCount() {
        try {
            String txt = driver.findElement(favoritesCount).getText();
            return Integer.parseInt(txt.trim());
        } catch (Exception e) {
            return -1;
        }
    }

    public void toggleFavorite() {
        wait.waitForClickableAndClick(favoriteButton);
    }
}

