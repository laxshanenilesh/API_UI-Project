package Base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ConfigManager.ConfigManager;


public class BaseTest {

    public WebDriver driver;

    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(Integer.parseInt(ConfigManager.get("implicit.wait")))
        );
        driver.get(ConfigManager.get("ui.base.url"));
    }

    public void tearDown() {
        driver.quit();
    }
}
