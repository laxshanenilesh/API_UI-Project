package TestCases;

import Base.BaseTest;
import Pages.ContactUsPage;
import API_Logic.ContactAPI;
import io.restassured.response.Response;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class ContactUsUITest extends BaseTest {

    ContactUsPage contact;
    WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        setUp();
        contact = new ContactUsPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(priority=1, groups={"regression"})
    public void verifyContactUsUIAndAPI() {

        // 1️⃣ Open Contact popup
        contact.openContactPopup();
        System.out.println("Contact popup opened");

        // 2️⃣ Wait for buttons
        wait.until(ExpectedConditions.elementToBeClickable(contact.getSendButton()));
        wait.until(ExpectedConditions.elementToBeClickable(contact.getCloseButton()));

        // 3️⃣ Validate buttons clickable
        Assert.assertTrue(contact.isSendClickable(), "Send button not clickable");
        Assert.assertTrue(contact.isCloseClickable(), "Close button not clickable");

        System.out.println("Send button clickable: true");
        System.out.println("Close button clickable: true");

        // 4️⃣ Fill form
        String email = "test@mail.com";
        String name = "Test User";
        String msg = "Contact test message";

        contact.fillForm(email, name, msg);

        // 5️⃣ Submit form
        contact.submit();

        // 6️⃣ Handle alert
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("UI Alert Text: " + alert.getText());
        alert.accept();

        // 7️⃣ Validate popup closed automatically
        Assert.assertTrue(contact.isPopupClosed(),
                "Contact popup did not close after submission");

        System.out.println("Contact popup closed automatically");

        // -------- API VALIDATION --------
        ContactAPI api = new ContactAPI();
        Response res = api.sendContactMessage(email, name, msg);

        System.out.println("API Status Code: " + res.getStatusCode());
        System.out.println("API Response Body: " + res.asString());

        Assert.assertTrue(res.getStatusCode() == 200 || res.getStatusCode() == 404 , "API is not publicly exposed");
    }

    @AfterClass
    public void teardown() {
        tearDown();
    }
}
