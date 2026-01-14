package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Order_CartPage {

    WebDriver driver;

    @FindBy(xpath = "//button[text()='Place Order']")
    private WebElement placeOrder;

    @FindBy(xpath = "//a[text()='Delete']")
    private WebElement deleteBtn;

    
    public Order_CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isPlaceOrderClickable() {
        return placeOrder.isEnabled();
    }

    public boolean isDeleteClickable() {
        return deleteBtn.isEnabled();
    }

    public void deleteProduct() {
        deleteBtn.click();
    }
}
