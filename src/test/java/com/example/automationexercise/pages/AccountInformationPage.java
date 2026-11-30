package com.example.automationexercise.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountInformationPage {
    private static final By ACCOUNT_INFORMATION_HEADING =
            By.xpath("//h2[contains(translate(., 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), 'ENTER ACCOUNT INFORMATION')]");
    private static final By ACCOUNT_CREATED = By.cssSelector("[data-qa='account-created']");
    private static final By CONTINUE_BUTTON = By.cssSelector("[data-qa='continue-button']");
    private static final By LOGGED_IN_AS = By.xpath("//a[contains(., 'Logged in as')]");
    private static final By CREATE_ACCOUNT_BUTTON = By.cssSelector("[data-qa='create-account']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AccountInformationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void completeRegistration(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ACCOUNT_INFORMATION_HEADING));

        driver.findElement(By.id("id_gender1")).click();
        driver.findElement(By.id("password")).sendKeys(password);
        selectValue("days", "1");
        selectValue("months", "1");
        selectValue("years", "2000");
        checkIfNeeded(By.id("newsletter"));
        checkIfNeeded(By.id("optin"));

        driver.findElement(By.id("first_name")).sendKeys("Automation");
        driver.findElement(By.id("last_name")).sendKeys("Tester");
        driver.findElement(By.id("company")).sendKeys("Example Test Company");
        driver.findElement(By.id("address1")).sendKeys("100 Test Automation Road");
        driver.findElement(By.id("address2")).sendKeys("Test District");
        new Select(driver.findElement(By.id("country"))).selectByVisibleText("India");
        driver.findElement(By.id("state")).sendKeys("Test State");
        driver.findElement(By.id("city")).sendKeys("Test City");
        driver.findElement(By.id("zipcode")).sendKeys("123456");
        driver.findElement(By.id("mobile_number")).sendKeys("9876543210");

        driver.findElement(By.cssSelector("[data-qa='create-account']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(ACCOUNT_CREATED));
        driver.findElement(CONTINUE_BUTTON).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGGED_IN_AS));
    }

    public boolean registrationFormIsValid() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ACCOUNT_INFORMATION_HEADING));
        WebElement createAccountButton = driver.findElement(CREATE_ACCOUNT_BUTTON);
        return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].form.checkValidity();", createAccountButton);
    }

    private void selectValue(String id, String value) {
        new Select(driver.findElement(By.id(id))).selectByValue(value);
    }

    private void checkIfNeeded(By locator) {
        WebElement checkbox = driver.findElement(locator);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }
}
