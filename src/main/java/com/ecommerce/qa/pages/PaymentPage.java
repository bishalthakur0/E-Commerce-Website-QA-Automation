package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage extends BaseTest {

    @FindBy(xpath = "//a[@title='Pay by bank wire']")
    WebElement payByBankWireOption;

    @FindBy(xpath = "//a[@title='Pay by check.']")
    WebElement payByCheckOption;

    public PaymentPage() {
        PageFactory.initElements(driver, this);
    }

    public OrderConfirmationPage selectPayByBankWire() {
        payByBankWireOption.click();
        return new OrderConfirmationPage();
    }

    public OrderConfirmationPage selectPayByCheck() {
        payByCheckOption.click();
        return new OrderConfirmationPage();
    }
}