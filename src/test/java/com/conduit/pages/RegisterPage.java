package com.conduit.pages;

import com.conduit.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private WebDriver driver;
    private WaitUtil wait;

    private By usernameInput = By.cssSelector("input[placeholder='Username']");
    private By emailInput = By.cssSelector("input[placeholder='Email']");
    private By passwordInput = By.cssSelector("input[placeholder='Password']");
    private By signUpButton = By.cssSelector("button[type='submit']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 15);
    }

    public void enterUsername(String username) { driver.findElement(usernameInput).sendKeys(username);}
    public void enterEmail(String email) { driver.findElement(emailInput).sendKeys(email);}
    public void enterPassword(String password) { driver.findElement(passwordInput).sendKeys(password);}
    public void clickSignUp() { wait.waitForClickableAndClick(signUpButton); }
}

