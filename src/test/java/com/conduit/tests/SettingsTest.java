package com.conduit.tests;

import com.conduit.base.BaseTest;
import com.conduit.pages.HomePage;
import com.conduit.pages.LoginPage;
import com.conduit.pages.SettingsPage;
import com.conduit.utils.ConfigReader;
import com.conduit.utils.ExcelUtils;
import org.testng.annotations.Test;
import java.util.List;
import java.util.Map;
import static org.testng.Assert.assertTrue;

public class SettingsTest extends BaseTest {

    @Test
    public void updateProfileSettings() {
        HomePage home = new HomePage(driver);
        home.clickSignIn();

        LoginPage login = new LoginPage(driver);
        List<Map<String,String>> rows = new ExcelUtils(ConfigReader.get("testdata.path")).getData("Login");
        login.login(rows.get(0).get("email"), rows.get(0).get("password"));
        assertTrue(home.isUserLoggedIn());

        // Navigate to settings
        driver.findElement(org.openqa.selenium.By.xpath("//a[contains(@href,'#/settings') or contains(.,'Settings')]")).click();

        SettingsPage settings = new SettingsPage(driver);
        String newBio = "Automation bio " + System.currentTimeMillis();
        settings.setBio(newBio);
        settings.setImage("https://www.example.com/avatar.png");
        settings.clickUpdate();

        // Validate: reload profile or settings page shows bio (quick assert presence of logout or reload)
        driver.navigate().refresh();
        assertTrue(driver.getPageSource().contains("Automation bio"), "Bio update should persist");
    }
}

