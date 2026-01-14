package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class LogoutPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//a[contains(text(),'Log out')]")
    WebElement logoutBtn;

    @FindBy(id = "login2")
    WebElement loginBtn;

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void logout() {

        try {
            // wait till visible
            wait.until(ExpectedConditions.visibilityOf(logoutBtn));

            // wait till clickable
            wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));

            // JS click → real world fix
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", logoutBtn);

        } catch (Exception e) {
            throw new RuntimeException("Logout failed: " + e.getMessage());
        }
    }

    public boolean isLoginVisible() {
        wait.until(ExpectedConditions.visibilityOf(loginBtn));
        return loginBtn.isDisplayed();
    }
}
