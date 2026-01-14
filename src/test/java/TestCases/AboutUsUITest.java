package TestCases;

import Base.BaseTest;
import Pages.AboutUsPage;
import Pages.LoginPage;
import Pages.SignupPage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.Random;

public class AboutUsUITest extends BaseTest {

    String username;
    String password;
    WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    
    public void setup() {
        setUp();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        username = "user" + System.currentTimeMillis();
        password = "Pass@" + new Random().nextInt(9999);

        System.out.println("Test User: " + username + " | " + password);
    }

    @Test(priority=1, groups={"regression"})
    public void verifyAboutUsPopup() {

        // ---------- Signup ----------
        SignupPage signup = new SignupPage(driver);
        signup.signup(username, password);

        try {
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            System.out.println("Signup Alert: " + alert.getText());
            alert.accept();
        } catch (Exception e) {
            System.out.println("No signup alert");
        }

        // ---------- Login ----------
        LoginPage login = new LoginPage(driver);
        login.login(username, password);

        WebElement welcomeUser = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));

        System.out.println("Welcome Text: " + welcomeUser.getText());
        Assert.assertTrue(welcomeUser.getText().contains(username),
                "Login failed, welcome text not visible");

        // ---------- About Us ----------
        AboutUsPage about = new AboutUsPage(driver);
        about.openAboutUs();

        WebElement modal = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("videoModal")));

        Assert.assertTrue(modal.isDisplayed(),
                "About Us modal is not displayed");

        System.out.println("About Us modal opened successfully");

        // ---------- Close About Us ----------
        about.closeAboutUs();

        wait.until(ExpectedConditions.invisibilityOf(modal));
        System.out.println("About Us modal closed successfully");
    }

    @AfterClass
    public void teardown() {
        tearDown();
    }
}
