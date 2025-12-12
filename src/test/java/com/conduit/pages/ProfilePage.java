package com.conduit.pages;

import com.conduit.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage {
    private WebDriver driver;
    private WaitUtil wait;

    private By followButton = By.cssSelector("button.btn.btn-sm");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 15);
    }

    public void clickFollow() { wait.waitForClickableAndClick(followButton); }

    public boolean isFollowing() {
        try {
            String txt = driver.findElement(followButton).getText();
            return txt.toLowerCase().contains("unfollow");
        } catch (Exception e) { return false; }
    }
}

