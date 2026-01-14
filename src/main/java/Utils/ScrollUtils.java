package Utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class ScrollUtils {

    public static void scrollIntoView(WebDriver driver, Object object) {

        if (object == null) {
            System.out.println("⚠️ Scroll skipped: Element is NULL");
            return;
        }

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", object);

        try {
            Thread.sleep(1000); // slow human-like scroll
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void slowScrollDown(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,400)");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
