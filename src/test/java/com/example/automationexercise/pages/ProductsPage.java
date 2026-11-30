package com.example.automationexercise.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
    private static final By ALL_PRODUCTS_HEADING =
            By.xpath("//h2[normalize-space()='All Products']");
    private static final By SEARCHED_PRODUCTS_HEADING =
            By.xpath("//h2[normalize-space()='Searched Products']");
    private static final By PRODUCT_CARDS = By.cssSelector(".features_items .product-image-wrapper");
    private static final By PRODUCT_NAMES = By.cssSelector(".features_items .productinfo p");
    private static final By SEARCH_INPUT = By.id("search_product");
    private static final By SEARCH_BUTTON = By.id("submit_search");

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;

    public ProductsPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.baseUrl = baseUrl.replaceAll("/+$", "");
    }

    public ProductsPage open() {
        driver.get(baseUrl + "/products");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ALL_PRODUCTS_HEADING));
        return this;
    }

    public boolean allProductsHeadingIsVisible() {
        return driver.findElement(ALL_PRODUCTS_HEADING).isDisplayed();
    }

    public void scrollThroughCatalog() {
        new Actions(driver)
                .scrollByAmount(0, 350)
                .pause(Duration.ofMillis(450))
                .scrollByAmount(0, 350)
                .pause(Duration.ofMillis(450))
                .scrollByAmount(0, -700)
                .pause(Duration.ofMillis(450))
                .perform();
    }

    public boolean searchedProductsHeadingIsVisible() {
        return driver.findElement(SEARCHED_PRODUCTS_HEADING).isDisplayed();
    }

    public boolean hasVisibleProducts() {
        return driver.findElements(PRODUCT_CARDS).stream().anyMatch(WebElement::isDisplayed);
    }

    public List<String> visibleProductNames() {
        return driver.findElements(PRODUCT_NAMES).stream()
                .filter(WebElement::isDisplayed)
                .map(WebElement::getText)
                .toList();
    }

    public void searchFor(String query) {
        WebElement searchInput = driver.findElement(SEARCH_INPUT);
        new Actions(driver)
                .scrollToElement(searchInput)
                .pause(Duration.ofMillis(450))
                .perform();
        searchInput.clear();
        searchInput.sendKeys(query);
        driver.findElement(SEARCH_BUTTON).click();
        WebElement resultsHeading =
                wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCHED_PRODUCTS_HEADING));
        new Actions(driver)
                .scrollToElement(resultsHeading)
                .pause(Duration.ofMillis(450))
                .perform();
    }
}
