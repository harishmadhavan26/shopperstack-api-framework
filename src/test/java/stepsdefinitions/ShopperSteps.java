package stepsdefinitions;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import endpoints.APIEndPoints;
import payloads.ShopperPayload;
import pojo.LoginPojo;
import pojo.ShopperPojo;
import specifications.RequestSpecs;
import specifications.ResponseSpecs;
import utils.TokenManager;

public class ShopperSteps {

    Response response;

    ShopperPojo shopperPayload;
    LoginPojo loginPayload;

    // ========================= REGISTER =========================

    @Given("User prepares shopper registration payload")
    public void user_prepares_shopper_registration_payload() {
        shopperPayload = ShopperPayload.registerPayload();
    }

    @When("User sends POST request for shopper registration")
    public void user_sends_post_request_for_shopper_registration() {

        response =
            given()
                .spec(RequestSpecs.requestSpec())
                .log().all()
                .queryParam("zoneId", "ALPHA")
                .body(shopperPayload)
            .when()
                .post(APIEndPoints.REGISTER);

        response.prettyPrint();
    }

    @Then("Shopper should be registered successfully")
    public void shopper_should_be_registered_successfully() {

        response.then()
                .spec(ResponseSpecs.responseSpec())
                .statusCode(201)
                .body("message", equalTo("Created"))
                .body("data.email", equalTo(shopperPayload.getEmail()))
                .time(lessThan(5000L));

        int shopperId = response.jsonPath().getInt("data.userId");

        Assert.assertTrue(shopperId > 0);

        System.out.println("SHOPPER ID: " + shopperId);
    }

    // ========================= LOGIN =========================

    @Given("User prepares shopper login payload")
    public void user_prepares_shopper_login_payload() {
        loginPayload = ShopperPayload.loginPayload();
    }

    @When("User sends POST request for shopper login")
    public void user_sends_post_request_for_shopper_login() {

        response =
            given()
                .spec(RequestSpecs.requestSpec())
                .log().all()
                .body(loginPayload)
            .when()
                .post(APIEndPoints.LOGIN);

        response.prettyPrint();
    }

    @Then("Login should be successful")
    public void login_should_be_successful() {

        response.then()
                .spec(ResponseSpecs.responseSpec())
                .statusCode(200)
                .body("message", equalTo("OK"));

        TokenManager.token =
                response.jsonPath().getString("data.jwtToken");

        TokenManager.shopperId =
                response.jsonPath().getInt("data.userId");

        Assert.assertNotNull(TokenManager.token);
        Assert.assertTrue(TokenManager.shopperId > 0);

        System.out.println("TOKEN: " + TokenManager.token);
        System.out.println("SHOPPER ID: " + TokenManager.shopperId);
    }

    // ========================= GET PROFILE =========================

    @When("User sends GET request for shopper profile")
    public void user_sends_get_request_for_shopper_profile() {

        response =
            given()
                .spec(RequestSpecs.requestSpec())
                .header("Authorization", "Bearer " + TokenManager.token)
                .pathParam("shopperId", TokenManager.shopperId)
            .when()
                .get(APIEndPoints.GET_SHOPPER);

        response.prettyPrint();
    }

    @Then("Shopper profile should be displayed successfully")
    public void shopper_profile_should_be_displayed_successfully() {

        response.then()
                .spec(ResponseSpecs.responseSpec())
                .statusCode(200)
                .body("data.userId", equalTo(TokenManager.shopperId))
                .time(lessThan(5000L));
    }
}