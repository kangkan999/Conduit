package com.conduit.pages;

import com.conduit.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    private WaitUtil wait;

    private By emailInput = By.cssSelector("input[placeholder='Email']");
    private By passwordInput = By.cssSelector("input[placeholder='Password']");
    private By signInButton = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 15);
    }

    public void login(String email, String password) {
        wait.waitForVisible(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        wait.waitForClickableAndClick(signInButton);
    }
}

