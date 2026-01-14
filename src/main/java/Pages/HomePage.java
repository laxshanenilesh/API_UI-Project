package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    @FindBy(id = "cat")
    private WebElement categories;

    @FindBy(linkText = "Phones")
    private WebElement phones;

    @FindBy(id = "next2")
    private WebElement nextBtn;

    @FindBy(id = "prev2")
    private WebElement prevBtn;

    @FindBy(linkText = "Samsung galaxy s6")
    private WebElement samsung;

    @FindBy(id = "cartur")
    private WebElement cartMenu;

    
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isCategoriesClickable() {
        return categories.isEnabled();
    }

    public void clickCategories() {
        categories.click();
    }

    public boolean isNextClickable() {
        return nextBtn.isEnabled();
    }

    public void clickNext() {
        nextBtn.click();
    }

    public boolean isPrevClickable() {
        return prevBtn.isEnabled();
    }

    public void clickPrev() {
        prevBtn.click();
    }

    public void clickPhones() {
        phones.click();
    }

    public void openSamsung() {
        samsung.click();
    }

    public void openCart() {
        cartMenu.click();
    }

	public Object getCategoriesElement() {
		 return categories;
		 }

	public Object getNextButton() {
		 return nextBtn;
	}

	public Object getPrevButton() {
		return prevBtn;
	}

	 public void clickCategory(String categoryName) {
	        WebElement category =
	                driver.findElement(By.linkText(categoryName));
	        category.click();
	}

	public void openProduct(String asString) {
		 WebElement product =
	                driver.findElement(By.linkText(asString));
	        product.click();
		
	}
}
