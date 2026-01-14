package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class LoginPage {

    WebDriver driver;

    @FindBy(id = "login2")
    WebElement loginLink;

    @FindBy(id = "loginusername")
    WebElement username;

    @FindBy(id = "loginpassword")
    WebElement password;

    @FindBy(xpath = "//button[text()='Log in']")
    WebElement loginBtn;

    @FindBy(id = "nameofuser")
    WebElement welcomeText;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String user, String pass) {
        loginLink.click();
        username.sendKeys(user);
        password.sendKeys(pass);
        loginBtn.click();
    }

    public String getWelcomeText() {
        return welcomeText.getText();
    }
}
