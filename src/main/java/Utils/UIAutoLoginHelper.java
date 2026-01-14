package Utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class UIAutoLoginHelper {

	public static void loginWithToken(WebDriver driver, String username) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "window.localStorage.setItem('user', arguments[0]);",username);
        driver.navigate().refresh();
    }
	
}
