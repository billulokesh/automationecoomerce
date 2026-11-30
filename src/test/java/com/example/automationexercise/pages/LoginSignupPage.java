package com.example.automationexercise.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginSignupPage {
    private static final By LOGIN_FORM = By.cssSelector("form[action='/login']");
    private static final By SIGNUP_FORM = By.cssSelector("form[action='/signup']");
    private static final By LOGIN_HEADING = By.xpath("//h2[normalize-space()='Login to your account']");
    private static final By SIGNUP_HEADING = By.xpath("//h2[normalize-space()='New User Signup!']");
    private static final By LOGIN_EMAIL = By.cssSelector("[data-qa='login-email']");
    private static final By LOGIN_PASSWORD = By.cssSelector("[data-qa='login-password']");
    private static final By SIGNUP_NAME = By.cssSelector("[data-qa='signup-name']");
    private static final By SIGNUP_EMAIL = By.cssSelector("[data-qa='signup-email']");

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl;

    public LoginSignupPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.baseUrl = baseUrl.replaceAll("/+$", "");
    }

    public LoginSignupPage open() {
        driver.get(baseUrl + "/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_HEADING));
        wait.until(ExpectedConditions.visibilityOfElementLocated(SIGNUP_HEADING));
        return this;
    }

    public boolean loginFormIsVisible() {
        return driver.findElement(LOGIN_FORM).isDisplayed();
    }

    public boolean signupFormIsVisible() {
        return driver.findElement(SIGNUP_FORM).isDisplayed();
    }

    public void enterLoginCredentials(String email, String password) {
        enter(LOGIN_EMAIL, email);
        enter(LOGIN_PASSWORD, password);
    }

    public void submitLogin() {
        driver.findElement(By.cssSelector("[data-qa='login-button']")).click();
    }

    public void enterSignupCredentials(String name, String email) {
        enter(SIGNUP_NAME, name);
        enter(SIGNUP_EMAIL, email);
    }

    public void submitSignup() {
        WebElement signupButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("[data-qa='signup-button']")));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", signupButton);
        try {
            signupButton.click();
        } catch (ElementClickInterceptedException exception) {
            System.err.println("Signup button was covered by an overlay; retrying its click through the DOM.");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signupButton);
        }
    }

    public boolean loginFormIsValid() {
        return formIsValid(LOGIN_FORM);
    }

    public boolean signupFormIsValid() {
        return formIsValid(SIGNUP_FORM);
    }

    public boolean signupEmailHasFormatError() {
        WebElement email = driver.findElement(SIGNUP_EMAIL);
        return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].validity.typeMismatch;", email);
    }

    public boolean loginEmailHasFormatError() {
        WebElement email = driver.findElement(LOGIN_EMAIL);
        return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].validity.typeMismatch;", email);
    }

    public boolean messageIsVisible(String message) {
        By messageLocator = By.xpath("//*[self::p or self::div][normalize-space()='" + message + "']");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(messageLocator)).isDisplayed();
    }

    private void enter(By locator, String value) {
        WebElement input = driver.findElement(locator);
        input.clear();
        if (!value.isEmpty()) {
            input.sendKeys(value);
        }
    }

    private boolean formIsValid(By locator) {
        return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].checkValidity();", driver.findElement(locator));
    }
}
