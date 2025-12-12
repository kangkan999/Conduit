package com.conduit.tests;

import com.conduit.base.BaseTest;
import com.conduit.pages.*;
import com.conduit.utils.ConfigReader;
import com.conduit.utils.ExcelUtils;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static org.testng.Assert.assertEquals;

public class FavoriteArticleTest extends BaseTest {

    @Test
    public void favoriteUnfavoriteTest() throws InterruptedException {
        // Login first
        HomePage home = new HomePage(driver);
        home.clickSignIn();
        LoginPage login = new LoginPage(driver);
        List<Map<String,String>> rows = new ExcelUtils(ConfigReader.get("testdata.path")).getData("Login");
        login.login(rows.get(0).get("email"), rows.get(0).get("password"));
        assert home.isUserLoggedIn();

        // Navigate to Global Feed article (first article)
        // For simplicity, open first article link by CSS
        // Wait a bit for feed to load then click first article link
        Thread.sleep(2000);
        driver.findElement(org.openqa.selenium.By.cssSelector("a.preview-link")).click();

        ArticlePage article = new ArticlePage(driver);
        int before = article.getFavoritesCount();
        article.toggleFavorite();
        Thread.sleep(1000);
        int afterFav = article.getFavoritesCount();
        // After favoriting, afterFav should be before+1 (or toggled)
        assertEquals(afterFav, before + 1, "Favorites should increment by 1 after favorite");

        // Unfavorite
        article.toggleFavorite();
        Thread.sleep(1000);
        int afterUnfav = article.getFavoritesCount();
        assertEquals(afterUnfav, before, "Favorites should revert after unfavorite");
    }

}
