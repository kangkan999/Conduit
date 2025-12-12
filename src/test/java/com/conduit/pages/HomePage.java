package com.conduit.pages;

import com.conduit.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    private WaitUtil wait;

    private By signInLink = By.xpath("//a[contains(.,'Sign in')]");
    private By signUpLink = By.xpath("//a[contains(.,'Sign up')]");
    private By newArticleLink = By.xpath("//a[contains(@href,'#/editor') or contains(.,'New Article')]");
    private By usernameNav = By.cssSelector("a.nav-link[href*='#/@']"); // top-right user link

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, Integer.parseInt(System.getProperty("explicitWait", "15")));
    }

    public void clickSignIn() {
        wait.waitForClickableAndClick(signInLink);
    }

    public void clickSignUp() {
        wait.waitForClickableAndClick(signUpLink);
    }

    public void clickNewArticle() {
        wait.waitForClickableAndClick(newArticleLink);
    }

    public boolean isUserLoggedIn() {
        try {
            return driver.findElements(usernameNav).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}

