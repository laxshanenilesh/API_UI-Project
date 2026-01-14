package TestCases;

import Base.BaseTest;
import Pages.*;
import API_Logic.ShopAPI;
import Utils.ScrollUtils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.*;

public class ShopEndToEndUITest extends BaseTest {

    HomePage home;
    ProductPage product;
    CartPage cart;
    ShopAPI api;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        setUp();
        RestAssured.baseURI = "https://api.demoblaze.com";

        home = new HomePage(driver);
        product = new ProductPage(driver);
        cart = new CartPage(driver);
        api = new ShopAPI();
    }

    @Test(groups = {"regression"})
    public void verifyCompleteShopFlow() {

        // 1️⃣ Categories
        Assert.assertTrue(home.isCategoriesClickable());
        home.clickCategories();
        System.out.println("Categories clicked");

        Response homeApi = api.getHome();
        System.out.println("HOME API Status: " + homeApi.getStatusCode());
        System.out.println(homeApi.asString());

        // 2️⃣ Scroll + Next / Previous
        ScrollUtils.slowScrollDown(driver);

        Assert.assertTrue(home.isNextClickable());
        home.clickNext();
        System.out.println("Next clicked");

        Assert.assertTrue(home.isPrevClickable());
        home.clickPrev();
        System.out.println("Previous clicked");

        // 3️⃣ Phones → Samsung
        home.clickPhones();
        home.openSamsung();
        System.out.println("Samsung Galaxy S6 opened");

        // 4️⃣ Add to Cart
        product.addProductToCart();

        String alertText = product.acceptAlert();
        System.out.println("UI Alert: " + alertText);
        Assert.assertTrue(alertText.contains("Product added"));

        String apiBody = "{\"id\":\"1\",\"cookie\":\"test\"}";
        System.out.println("===== API ADD CART REQUEST =====");
        System.out.println(apiBody);

        Response addRes = api.addToCart(apiBody);
        System.out.println("Status: " + addRes.getStatusCode());
        System.out.println(addRes.asString());

        // 5️⃣ Cart
        home.openCart();
        System.out.println("Cart opened");

        Assert.assertTrue(cart.isPlaceOrderClickable());
        System.out.println("Place Order clickable");

        // 6️⃣ Scroll + Delete
        ScrollUtils.scrollIntoView(driver, cart.getDeleteBtn());

        Assert.assertTrue(cart.isDeleteClickable());
        cart.deleteProduct();
        System.out.println("Product deleted from cart (UI)");

        Response delRes = api.deleteFromCart(apiBody);
        System.out.println("===== API DELETE CART =====");
        System.out.println("Status: " + delRes.getStatusCode());
        System.out.println(delRes.asString());

        Assert.assertTrue(delRes.getStatusCode() == 404|| delRes.getStatusCode() == 404);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownTest() {
        tearDown();
    }
}
