package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseTest {

    // Page Factory - Object Repository:
    @FindBy(id = "ap_email")
    WebElement email;

    @FindBy(id = "continue")
    WebElement continueButton;

    @FindBy(id = "ap_password")
    WebElement password;

    @FindBy(id = "signInSubmit")
    WebElement signInBtn;

    // No direct authentication page label on Amazon's login flow, will remove or adjust as needed.

    @FindBy(xpath = "//div[@class='alert alert-danger']//li")
    WebElement errorMessage;

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    public String validateLoginPageTitle() {
        return driver.getTitle();
    }

    // This method is no longer applicable for Amazon's login flow and will be removed.

    public HomePage login(String un, String pwd) {
        email.sendKeys(un);
        continueButton.click();
        password.sendKeys(pwd);
        signInBtn.click();
        return new HomePage(driver);
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}