# AutomationExercise UI tests

Selenium and TestNG tests for product search, new-user registration, and login at `https://automationexercise.com`.
The browser is headed by default. Each test class uses one browser session and closes it when the class finishes.

## Requirements

- Java 17 or newer
- Maven 3.9+
- Microsoft Edge

Selenium Manager obtains the matching Edge WebDriver.

## Run with Maven

Set credentials for an existing account in the PowerShell session, then run the configured TestNG suite:

```powershell
$env:AUTOMATIONEXERCISE_EMAIL = "your-existing-account@example.com"
$env:AUTOMATIONEXERCISE_PASSWORD = "your-existing-password"
mvn test
```

The credentials are read from environment variables and are not stored in the source code. The product-page tests and the valid-login test use this existing account. The new-user registration test creates a unique temporary account and deletes it afterward.

To run just one class:

```powershell
mvn -Dtest=ProductsPageTests test
mvn -Dtest=SignupLoginTests test
```

The default `browser.headless=false` opens Edge visibly. To run headlessly:

```powershell
mvn test "-Dbrowser.headless=true"
```

The product-page scenarios visibly scroll through the catalog. Keep the browser headed to watch those actions.

## Run the TestNG suite in Eclipse

1. Import this folder using **File > Import > Maven > Existing Maven Projects**.
2. Install the TestNG for Eclipse plugin if it is not already installed.
3. Set `AUTOMATIONEXERCISE_EMAIL` and `AUTOMATIONEXERCISE_PASSWORD` under **Run Configurations > Environment**.
4. Right-click `testng.xml` and select **Run As > TestNG Suite**.

## Coverage

The configured suite contains five test cases:

- **Product positive:** Search for `Blue Top` and verify it appears in the results.
- **Product negative:** Search for a unique non-matching value and verify no product cards appear.
- **Registration positive:** Register a new unique user, verify registration succeeded, then delete the temporary account.
- **Login negative:** Submit an unknown email and invalid password; verify the login error appears.
- **Login positive:** Log in with the existing account and verify the logged-in state.

ExtentReports generates an interactive dashboard at `target\extent-reports\extent-report.html`.
The public practice site may show automated-traffic restrictions or overlays; if it blocks an action, the relevant test will fail.
