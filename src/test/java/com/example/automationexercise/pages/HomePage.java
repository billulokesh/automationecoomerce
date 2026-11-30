package com.example.automationexercise.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    private static final By LOGGED_IN_AS = By.xpath("//a[contains(., 'Logged in as')]");
    private static final By LOGOUT_LINK = By.cssSelector("a[href='/logout']");
    private static final By DELETE_ACCOUNT_LINK = By.cssSelector("a[href='/delete_account']");
    private static final By ACCOUNT_DELETED = By.cssSelector("[data-qa='account-deleted']");
    private static final By CONTINUE_BUTTON = By.cssSelector("[data-qa='continue-button']");

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;

    public HomePage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.baseUrl = baseUrl.replaceAll("/+$", "");
    }

    public boolean isLoggedIn() {
        return !driver.findElements(LOGGED_IN_AS).isEmpty()
                && !driver.findElements(LOGOUT_LINK).isEmpty();
    }

    public void waitUntilLoggedIn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGGED_IN_AS));
    }

    public void logout() {
        driver.findElement(LOGOUT_LINK).click();
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    public void deleteAccount() {
        driver.findElement(DELETE_ACCOUNT_LINK).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(ACCOUNT_DELETED));
    }

    public boolean accountDeletedMessageIsVisible() {
        return driver.findElement(ACCOUNT_DELETED).isDisplayed();
    }

    public void continueAfterAccountDeletion() {
        driver.findElement(CONTINUE_BUTTON).click();
        wait.until(ExpectedConditions.urlToBe(baseUrl + "/"));
    }
}
