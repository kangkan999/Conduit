package com.conduit.pages;

import com.conduit.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SettingsPage {
    private WebDriver driver;
    private WaitUtil wait;

    private By imageInput = By.cssSelector("input[placeholder='URL of profile picture']");
    private By usernameInput = By.cssSelector("input[placeholder='Your username']");
    private By bioInput = By.cssSelector("textarea[placeholder='Short bio about you']");
    private By emailInput = By.cssSelector("input[placeholder='Email']");
    private By passwordInput = By.cssSelector("input[placeholder='New Password']");
    private By updateButton = By.xpath("//button[contains(.,'Update Settings')]");

    public SettingsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 15);
    }

    public void setImage(String url) { driver.findElement(imageInput).clear(); driver.findElement(imageInput).sendKeys(url); }
    public void setBio(String bio) { driver.findElement(bioInput).clear(); driver.findElement(bioInput).sendKeys(bio); }
    public void clickUpdate() { wait.waitForClickableAndClick(updateButton); }
}

