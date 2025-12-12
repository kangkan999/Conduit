package com.conduit.pages;

import com.conduit.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EditorPage {
    private WebDriver driver;
    private WaitUtil wait;

    private By titleInput = By.cssSelector("input[placeholder='Article Title']");
    private By descriptionInput = By.cssSelector("input[placeholder=\"What's this article about?\"]");
    private By bodyInput = By.cssSelector("textarea[placeholder='Write your article (in markdown)']");
    private By tagsInput = By.cssSelector("input[placeholder='Enter tags']");
    private By publishButton = By.cssSelector("button[type='button']"); // conservative selector; we'll filter

    public EditorPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 15);
    }

    public void enterTitle(String t) { wait.waitForVisible(titleInput).sendKeys(t); }
    public void enterDescription(String d) { driver.findElement(descriptionInput).sendKeys(d); }
    public void enterBody(String b) { driver.findElement(bodyInput).sendKeys(b); }
    public void enterTags(String tags) {
        driver.findElement(tagsInput).sendKeys(tags);
        driver.findElement(tagsInput).sendKeys("\n"); // try enter to add tag
    }

    public void clickPublish() {
        // find the button that contains Publish Article text
        By publish = By.xpath("//button[contains(.,'Publish Article')]");
        wait.waitForClickableAndClick(publish);
    }
}

