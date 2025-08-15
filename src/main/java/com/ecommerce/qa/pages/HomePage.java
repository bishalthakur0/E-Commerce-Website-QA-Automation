package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.PageFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.Duration;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;

public class HomePage extends BaseTest {

    // Page Factory - Object Repository:
    @FindBy(xpath = "//a[@id='nav-link-accountList']")
    WebElement signInLink;

    @FindBy(id = "search_query_top")
    WebElement searchBox;

    @FindBy(name = "submit_search")
    WebElement searchButton;

    private static final Logger logger = LogManager.getLogger(HomePage.class);

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public LoginPage clickSignInLink() {
        logger.info("Attempting to hover over Account & Lists and click Sign In.");
        try {
            logger.debug("Attempting to move to signInLink.");
            Actions actions = new Actions(driver);
            actions.moveToElement(signInLink).build().perform();
            logger.debug("Hovered over signInLink. Waiting for Sign In button.");
            WebElement signInButton = new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(ExpectedConditions.elementToBeClickable(org.openqa.selenium.By.xpath("//div[@id='nav-flyout-accountList']//a[contains(@data-nav-role, 'signin')]")));
            signInButton.click();
            logger.info("Sign In button clicked.");
        } catch (TimeoutException e) {
            logger.error("TimeoutException: Sign In button not clickable within 20 seconds.");
            logger.error("Current URL: " + driver.getCurrentUrl());
            logger.error("Page Source: " + driver.getPageSource());
            throw e;
        }
        return new LoginPage();
    }

    public String verifyHomePageTitle() {
        return driver.getTitle();
    }



    public ProductSearchPage searchProduct(String productName) {
        searchBox.sendKeys(productName);
        searchButton.click();
        return new ProductSearchPage();
    }
}