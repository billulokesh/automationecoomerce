package com.example.automationexercise.tests;

import com.example.automationexercise.model.TestAccount;
import com.example.automationexercise.pages.AccountInformationPage;
import com.example.automationexercise.pages.HomePage;
import com.example.automationexercise.pages.LoginSignupPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BaseTest {
    protected WebDriver driver;
    protected String baseUrl;

    @BeforeClass
    public void startBrowser() {
        baseUrl = System.getProperty("automationexercise.baseUrl", "https://automationexercise.com")
                .replaceAll("/+$", "");
        EdgeOptions options = new EdgeOptions();
        if (Boolean.parseBoolean(System.getProperty("browser.headless", "false"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,1000");
        driver = new EdgeDriver(options);
    }

    @AfterClass(alwaysRun = true)
    public void stopBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected TestAccount createTestAccount() {
        TestAccount account = TestAccount.unique();
        LoginSignupPage loginSignupPage = new LoginSignupPage(driver, baseUrl).open();
        loginSignupPage.enterSignupCredentials(account.name(), account.email());
        loginSignupPage.submitSignup();
        new AccountInformationPage(driver).completeRegistration(account.password());
        return account;
    }

    protected void deleteTestAccount(TestAccount account) {
        HomePage homePage = new HomePage(driver, baseUrl);
        if (!homePage.isLoggedIn()) {
            LoginSignupPage loginSignupPage = new LoginSignupPage(driver, baseUrl).open();
            loginSignupPage.enterLoginCredentials(account.email(), account.password());
            loginSignupPage.submitLogin();
            homePage.waitUntilLoggedIn();
        }
        homePage.deleteAccount();
        homePage.continueAfterAccountDeletion();
    }

    protected HomePage loginAsConfiguredUser() {
        String email = System.getenv("AUTOMATIONEXERCISE_EMAIL");
        String password = System.getenv("AUTOMATIONEXERCISE_PASSWORD");
        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            throw new IllegalStateException(
                    "Set AUTOMATIONEXERCISE_EMAIL and AUTOMATIONEXERCISE_PASSWORD to an existing account");
        }

        LoginSignupPage loginSignupPage = new LoginSignupPage(driver, baseUrl).open();
        loginSignupPage.enterLoginCredentials(email, password);
        loginSignupPage.submitLogin();
        HomePage homePage = new HomePage(driver, baseUrl);
        homePage.waitUntilLoggedIn();
        return homePage;
    }
}
