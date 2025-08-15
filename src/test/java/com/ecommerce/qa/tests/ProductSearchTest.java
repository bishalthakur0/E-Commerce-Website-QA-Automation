package com.ecommerce.qa.tests;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.ProductSearchPage;
import com.ecommerce.qa.util.TestUtil;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ProductSearchTest extends BaseTest {

    HomePage homePage;
    ProductSearchPage productSearchPage;

    public ProductSearchTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        setup("chrome");
        homePage = new HomePage(driver);
    }

    @DataProvider(name = "getSearchTestData")
    public Object[][] getSearchTestData() {
        Object data[][] = TestUtil.getTestData("Search");
        return data;
    }

    @Test(priority = 1, dataProvider = "getSearchTestData")
    public void searchProductTest(String productName, String expectedResult) {
        productSearchPage = homePage.searchProduct(productName);
        if (expectedResult.equalsIgnoreCase("found")) {
            Assert.assertTrue(productSearchPage.getNumberOfProductResults() > 0, "No products found for valid search query");
            Assert.assertTrue(productSearchPage.isProductDisplayed(productName), "Product not displayed in search results");
        } else if (expectedResult.equalsIgnoreCase("notfound")) {
            String noResultsMsg = productSearchPage.getNoResultsMessage();
            Assert.assertTrue(noResultsMsg.contains("No results were found for your search"), "No results message not displayed for invalid search query");
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}