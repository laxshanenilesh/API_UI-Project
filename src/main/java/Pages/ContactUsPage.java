package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage {

    WebDriver driver;

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'Contact')]")
    private WebElement contactMenu;

    @FindBy(id = "exampleModal")
    private WebElement contactModal;

    @FindBy(id = "recipient-email")
    private WebElement email;

    @FindBy(id = "recipient-name")
    private WebElement name;

    @FindBy(id = "message-text")
    private WebElement message;

    @FindBy(xpath = "//button[text()='Send message']")
    private WebElement sendButton;

    @FindBy(xpath = "//button[text()='Close']")
    private WebElement closeButton;

    // Actions
    public void openContactPopup() {
        contactMenu.click();
    }

    public void fillForm(String e, String n, String m) {
        email.sendKeys(e);
        name.sendKeys(n);
        message.sendKeys(m);
    }

    public void submit() {
        sendButton.click();
    }

    // Validations
    public boolean isSendClickable() {
        return sendButton.isEnabled();
    }

    public boolean isCloseClickable() {
        return closeButton.isEnabled();
    }

    public boolean isPopupClosed() {
        try {
            return !contactModal.isDisplayed();
        } catch (Exception e) {
            return true;
        }
    }

    // Getters
    public WebElement getSendButton() {
        return sendButton;
    }

    public WebElement getCloseButton() {
        return closeButton;
    }
}
