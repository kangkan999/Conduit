package com.conduit.tests;

import com.conduit.base.BaseTest;
import com.conduit.pages.*;
import com.conduit.utils.ConfigReader;
import com.conduit.utils.ExcelUtils;
import org.testng.annotations.*;

import java.util.List;
import java.util.Map;

import static org.testng.Assert.assertTrue;

public class CreateArticleTest extends BaseTest {

    @BeforeMethod
    public void login() {
        HomePage home = new HomePage(driver);
        home.clickSignIn();
        LoginPage login = new LoginPage(driver);
        List<Map<String,String>> rows = new ExcelUtils(ConfigReader.get("testdata.path")).getData("Login");
        login.login(rows.get(0).get("email"), rows.get(0).get("password"));
        assertTrue(home.isUserLoggedIn(), "Precondition: user should be logged in");
    }

    @Test(dataProvider = "articleData")
    public void createArticle(Map<String,String> row) {
        HomePage home = new HomePage(driver);
        home.clickNewArticle();

        EditorPage editor = new EditorPage(driver);
        editor.enterTitle(row.get("title"));
        editor.enterDescription(row.get("description"));
        editor.enterBody(row.get("body"));
        editor.enterTags(row.get("tags"));
        editor.clickPublish();

        ArticlePage article = new ArticlePage(driver);
        // Basic check: favorite button / article body exists (quick smoke)
        assertTrue(article.getFavoritesCount() != -1, "Article page should show favorites count");
    }

    @DataProvider(name = "articleData")
    public Object[][] articleData() {
        List<Map<String,String>> rows = new ExcelUtils(ConfigReader.get("testdata.path")).getData("CreateArticle");
        Object[][] out = new Object[rows.size()][1];
        for (int i=0;i<rows.size();i++) out[i][0] = rows.get(i);
        return out;
    }
}

