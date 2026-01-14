package TestCases;

import Base.BaseTest;
import Pages.*;
import API_Logic.ShopAPI;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.*;

public class CartUITest extends BaseTest {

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
        Assert.assertEquals(homeApi.getStatusCode(), 200);

        // 2️⃣ Next / Previous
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
        Assert.assertTrue(alertText.contains("Product added"));
        System.out.println("Add to cart popup validated");

        String apiBody = "{\"id\":\"1\",\"cookie\":\"test\"}";
        Response addRes = api.addToCart(apiBody);
        Assert.assertEquals(addRes.getStatusCode(), 200);

        // 5️⃣ Cart
        home.openCart();
        Assert.assertTrue(cart.isPlaceOrderClickable());
        System.out.println("Place Order visible");

        // 6️⃣ Delete
        Assert.assertTrue(cart.isDeleteClickable());
        cart.deleteProduct();
        System.out.println("Product deleted from cart");

        Response delRes = api.deleteFromCart(apiBody);
        Assert.assertEquals(delRes.getStatusCode(), 200);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        tearDown();
    }
}
