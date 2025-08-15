package com.ecommerce.qa.tests;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.LoginPage;
import com.ecommerce.qa.util.TestUtil;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    LoginPage loginPage;
    HomePage homePage;

    public LoginTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        setup("chrome"); // You can parameterize this later via TestNG XML
        homePage = new HomePage(driver);
        loginPage = homePage.clickSignInLink();
    }

    @Test(priority = 1)
    public void loginPageTitleTest() {
        String title = loginPage.validateLoginPageTitle();
        Assert.assertTrue(title.contains("Amazon"), "Login page title does not contain 'Amazon'");
    }

    @DataProvider(name = "getLoginTestData")
    public Object[][] getLoginTestData() {
        Object data[][] = TestUtil.getTestData("Login");
        return data;
    }

    @Test(priority = 3, dataProvider = "getLoginTestData")
    public void loginTest(String username, String password, String expectedResult) {
        if (expectedResult.equalsIgnoreCase("success")) {
            homePage = loginPage.login(username, password);
            String homePageTitle = homePage.verifyHomePageTitle();
            Assert.assertEquals(homePageTitle, "My Store", "Login successful but home page title not matched");
        } else if (expectedResult.equalsIgnoreCase("failure")) {
            loginPage.login(username, password);
            String errorMessage = loginPage.getErrorMessage();
            Assert.assertTrue(errorMessage.contains("Authentication failed."), "Error message not displayed for invalid login");
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}