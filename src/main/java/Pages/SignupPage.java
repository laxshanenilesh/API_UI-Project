package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignupPage {

    WebDriver driver;

    @FindBy(id = "signin2")
    WebElement signupLink;

    @FindBy(id = "sign-username")
    WebElement username;

    @FindBy(id = "sign-password")
    WebElement password;

    @FindBy(xpath = "//button[text()='Sign up']")
    WebElement signupBtn;

    public SignupPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void signup(String user, String pass) {
        signupLink.click();
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> username.isDisplayed());

        username.sendKeys(user);
        password.sendKeys(pass);
        signupBtn.click();
    }
}
