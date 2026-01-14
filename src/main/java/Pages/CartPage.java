package Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

    WebDriver driver;

    // -------- LOCATORS --------

    @FindBy(id = "cartur")
    private WebElement cartMenu;

    @FindBy(xpath = "//button[text()='Place Order']")
    private WebElement placeOrderBtn;

    @FindBy(xpath = "//a[text()='Delete']")
    private WebElement deleteBtn;

    @FindBy(id = "name")
    private WebElement name;

    @FindBy(id = "country")
    private WebElement country;

    @FindBy(id = "city")
    private WebElement city;

    @FindBy(id = "card")
    private WebElement card;

    @FindBy(id = "month")
    private WebElement month;

    @FindBy(id = "year")
    private WebElement year;

    @FindBy(xpath = "//button[text()='Purchase']")
    private WebElement purchaseBtn;

    @FindBy(xpath = "//h2[text()='Thank you for your purchase!']")
    private WebElement successMsg;

    @FindBy(xpath = "//button[text()='OK']")
    private WebElement successOkBtn;

    @FindBy(xpath = "//a[text()='Home ']")
    private WebElement homeBtn;

    // -------- CONSTRUCTOR --------
    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // -------- ACTIONS --------

    public void openCart() {
        cartMenu.click();
    }

    // ✅ UPDATED
    public boolean isPlaceOrderClickable() {
        return placeOrderBtn.isDisplayed() && placeOrderBtn.isEnabled();
    }

    public void clickPlaceOrder() {
        placeOrderBtn.click();
    }

    // ✅ UPDATED (clear added)
    public void fillOrderDetails(String n, String c, String ct, String cd, String m, String y) {
        name.clear();     name.sendKeys(n);
        country.clear();  country.sendKeys(c);
        city.clear();     city.sendKeys(ct);
        card.clear();     card.sendKeys(cd);
        month.clear();    month.sendKeys(m);
        year.clear();     year.sendKeys(y);
    }

    public void clickPurchase() {
        purchaseBtn.click();
    }

    public String getSuccessMessage() {
        return successMsg.getText();
    }

    public void closeSuccessPopup() {
        successOkBtn.click();
    }

    public void goToHomeUsingJS() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", homeBtn);
    }

    // -------- DELETE METHODS --------

    public boolean isDeleteClickable() {
        return deleteBtn.isDisplayed() && deleteBtn.isEnabled();
    }

    public void deleteProduct() {
        deleteBtn.click();
    }

    public WebElement getDeleteBtn() {
        return deleteBtn;
    }
}
