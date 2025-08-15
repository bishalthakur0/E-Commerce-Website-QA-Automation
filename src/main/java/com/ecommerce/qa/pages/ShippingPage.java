package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShippingPage extends BaseTest {

    @FindBy(id = "cgv")
    WebElement termsOfServiceCheckbox;

    @FindBy(name = "processCarrier")
    WebElement proceedToCheckoutButton;

    public ShippingPage() {
        PageFactory.initElements(driver, this);
    }

    public void agreeToTermsOfService() {
        termsOfServiceCheckbox.click();
    }

    public PaymentPage clickProceedToCheckout() {
        proceedToCheckoutButton.click();
        return new PaymentPage();
    }
}