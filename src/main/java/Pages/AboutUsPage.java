package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AboutUsPage {

    WebDriver driver;

    public AboutUsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "About us")
    private WebElement aboutUsLink;

    @FindBy(id = "videoModal")
    private WebElement aboutUsModal;

    @FindBy(xpath = "//div[@id='videoModal']//button[text()='Close']")
    private WebElement closeButton;

    public void openAboutUs() {
        aboutUsLink.click();
    }

    public boolean isModalDisplayed() {
        return aboutUsModal.isDisplayed();
    }

    public void closeAboutUs() {
        closeButton.click();
    }
}
