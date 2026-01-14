package TestCases;

import org.testng.Assert;
import org.testng.annotations.*;
import Base.BaseTest;
import Pages.*;
import API_Logic.AuthAPI;
import io.restassured.response.Response;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Random;

public class SignupLoginLogoutTest extends BaseTest {

    String username;
    String password;
    WebDriverWait wait;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        setUp();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        username = "user" + System.currentTimeMillis();
        password = "Pass@" + new Random().nextInt(9999);

        System.out.println("Generated User → " + username + " | " + password);
    }

    // ---------------- SIGNUP ----------------
    @Test(priority = 1, groups = {"sanity"})
    public void signupTest() {

        SignupPage signup = new SignupPage(driver);
        signup.signup(username, password);

        handleAlertIfPresent("Signup");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login2")));
        Assert.assertTrue(driver.findElement(By.id("login2")).isDisplayed(),
                "Signup failed");
    }

    // ---------------- UI LOGIN ----------------
    @Test(priority = 2, dependsOnMethods = "signupTest", groups = {"sanity"})
    public void loginTest() {

        LoginPage login = new LoginPage(driver);
        login.login(username, password);

        // If alert comes → fail test
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            String text = alert.getText();
            alert.accept();

            Assert.fail("Login failed due to alert: " + text);

        } catch (TimeoutException e) {
            // Login successful
            WebElement welcome = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser"))
            );

            Assert.assertTrue(
                    welcome.getText().contains(username),
                    "Welcome text not visible"
            );

            System.out.println("UI Login successful");
        }
    }

    // ---------------- UI LOGOUT ----------------
    @Test(priority = 3, dependsOnMethods = "loginTest", groups = {"sanity"})
    public void logoutUITest() {

        LogoutPage logout = new LogoutPage(driver);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(),'Log out')]")
        ));

        logout.logout();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login2")));

        Assert.assertTrue(logout.isLoginVisible(),
                "Logout failed");

        System.out.println("UI Logout successful");
    }

    // ---------------- API LOGIN ----------------
    @Test(priority = 4, dependsOnMethods = "loginTest")
    public void loginAPITest() {

        Response res = new AuthAPI().login(username, password);

        System.out.println("API Login Status: " + res.getStatusCode());
        System.out.println("API Login Response: " + res.asString());

        Assert.assertEquals(res.getStatusCode(), 200,
                "API Login failed");
    }

    // ---------------- API LOGOUT ----------------
    @Test(priority = 5, dependsOnMethods = "logoutUITest")
    public void logoutAPITest() {

        Response res = new AuthAPI().logout();

        System.out.println("API Logout Status: " + res.getStatusCode());

        // Demoblaze does not support logout API
        Assert.assertEquals(res.getStatusCode(), 404);
    }

    @AfterClass(alwaysRun = true)
    public void tearDownTest() {
        tearDown();
    }

    // ---------------- COMMON ALERT HANDLER ----------------
    private void handleAlertIfPresent(String action) {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            System.out.println(action + " Alert: " + alert.getText());
            alert.accept();
        } catch (TimeoutException e) {
            System.out.println("No alert for " + action);
        }
    }
}
