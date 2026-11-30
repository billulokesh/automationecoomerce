package com.example.automationexercise.tests;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import com.example.automationexercise.pages.HomePage;
import com.example.automationexercise.pages.ProductsPage;
import java.util.UUID;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ProductsPageTests extends BaseTest {
    @BeforeClass
    public void loginAsValidUser() {
        HomePage homePage = loginAsConfiguredUser();
        assertTrue(homePage.isLoggedIn(), "A valid user should be logged in before product-page scenarios");
    }

    @Test(priority = 1)
    public void searchFindsMatchingProduct() {
        ProductsPage page = new ProductsPage(driver, baseUrl).open();
        page.scrollThroughCatalog();
        page.searchFor("Blue Top");

        assertTrue(page.searchedProductsHeadingIsVisible(), "Search results heading should be visible");
        assertTrue(page.visibleProductNames().stream()
                        .anyMatch(name -> name.equalsIgnoreCase("Blue Top")),
                "Search should include the matching product");
    }

    @Test(priority = 2)
    public void searchWithNoMatchingProductShowsNoResults() {
        ProductsPage page = new ProductsPage(driver, baseUrl).open();
        page.scrollThroughCatalog();
        page.searchFor("no-such-product-" + UUID.randomUUID());

        assertTrue(page.searchedProductsHeadingIsVisible(), "Search results heading should be visible");
        assertFalse(page.hasVisibleProducts(), "An unmatched search should not show product cards");
    }
}
