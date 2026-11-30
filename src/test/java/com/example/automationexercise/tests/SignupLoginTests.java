package com.example.automationexercise.tests;

import static org.testng.Assert.assertTrue;

import com.example.automationexercise.model.TestAccount;
import com.example.automationexercise.pages.HomePage;
import com.example.automationexercise.pages.LoginSignupPage;
import java.util.UUID;
import org.testng.annotations.Test;

public class SignupLoginTests extends BaseTest {
    @Test(priority = 1)
    public void newUserRegistrationSucceeds() {
        TestAccount account = createTestAccount();
        try {
            assertTrue(new HomePage(driver, baseUrl).isLoggedIn(),
                    "A newly registered user should be logged in");
        } finally {
            deleteTestAccount(account);
        }
    }

    @Test(priority = 2)
    public void invalidLoginDisplaysError() {
        LoginSignupPage page = new LoginSignupPage(driver, baseUrl).open();
        String unknownEmail = "unknown-" + UUID.randomUUID() + "@example.com";
        page.enterLoginCredentials(unknownEmail, "InvalidPassword!123");
        page.submitLogin();

        assertTrue(page.messageIsVisible("Your email or password is incorrect!"),
                "Invalid credentials should display the login error");
    }

    @Test(priority = 3)
    public void validLoginSucceeds() {
        HomePage homePage = loginAsConfiguredUser();

        assertTrue(homePage.isLoggedIn(), "Valid credentials should logs the user in");
        homePage.logout();
    }
}
