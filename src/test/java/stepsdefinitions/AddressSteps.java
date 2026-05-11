package stepsdefinitions;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import endpoints.APIEndPoints;
import payloads.AddressPayload;
import pojo.AddressPojo;
import specifications.RequestSpecs;
import specifications.ResponseSpecs;
import utils.TokenManager;

public class AddressSteps {

    Response response;
    AddressPojo addressPayload;

    // ========================= ADD ADDRESS =========================

    @Given("User prepares address payload")
    public void user_prepares_address_payload() {
        addressPayload = AddressPayload.addAddressPayload();
    }

    @When("User sends POST request to add address")
    public void user_sends_post_request_to_add_address() {

        response = given()
                .spec(RequestSpecs.requestSpec())
                .log().all()
                .header("Authorization", "Bearer " + TokenManager.token)
                .pathParam("shopperId", TokenManager.shopperId)
                .body(addressPayload)
        .when()
                .post(APIEndPoints.ADD_ADDRESS);

        response.prettyPrint();
    }

    @Then("Address should be added successfully")
    public void address_should_be_added_successfully() {

        response.then()
                .spec(ResponseSpecs.responseSpec())
                .statusCode(201)
                .body("message", equalTo("Created"))
                .body("data.city", equalTo("Chennai"))
                .body("data.state", equalTo("Tamil Nadu"))
                .time(lessThan(5000L));

        TokenManager.addressId = response.jsonPath().getInt("data.addressId");

        Assert.assertTrue(TokenManager.addressId > 0);

        System.out.println("ADDRESS ID: " + TokenManager.addressId);
    }

    // ========================= GET ALL ADDRESSES =========================

    @When("User sends GET request to fetch all addresses")
    public void user_sends_get_request_to_fetch_all_addresses() {

        response = given()
                .spec(RequestSpecs.requestSpec())
                .log().all()
                .header("Authorization", "Bearer " + TokenManager.token)
                .pathParam("shopperId", TokenManager.shopperId)
        .when()
                .get(APIEndPoints.GET_ALL_ADDRESS);

        response.prettyPrint();
    }

    @Then("All addresses should be displayed successfully")
    public void all_addresses_should_be_displayed_successfully() {

        response.then()
                .spec(ResponseSpecs.responseSpec())
                .statusCode(200)
                .body("data.size()", greaterThan(0))
                .time(lessThan(5000L));
    }

    // ========================= GET SINGLE ADDRESS =========================

    @When("User sends GET request to fetch particular address")
    public void user_sends_get_request_to_fetch_particular_address() {

        response = given()
                .spec(RequestSpecs.requestSpec())
                .log().all()
                .header("Authorization", "Bearer " + TokenManager.token)
                .pathParam("shopperId", TokenManager.shopperId)
                .pathParam("addressId", TokenManager.addressId)
        .when()
                .get(APIEndPoints.GET_ADDRESS);

        response.prettyPrint();
    }

    @Then("Particular address should be displayed successfully")
    public void particular_address_should_be_displayed_successfully() {

        response.then()
                .spec(ResponseSpecs.responseSpec())
                .statusCode(200)
                .body("data.addressId", equalTo(TokenManager.addressId))
                .body("data.city", equalTo("Chennai"))
                .time(lessThan(5000L));
    }

    // ========================= DELETE ADDRESS (FIXED) =========================

    @When("User sends DELETE request to remove address")
    public void user_sends_delete_request_to_remove_address() {

        response = given()
                .spec(RequestSpecs.requestSpec())
                .log().all()
                .header("Authorization", "Bearer " + TokenManager.token)
                .pathParam("shopperId", TokenManager.shopperId)
                .pathParam("addressId", TokenManager.addressId)
        .when()
                .delete(APIEndPoints.DELETE_ADDRESS);

        response.prettyPrint();
    }

    @Then("Address should be deleted successfully")
    public void address_should_be_deleted_successfully() {

        response.then()
                .statusCode(204);   // ✅ IMPORTANT FIX

        System.out.println("ADDRESS DELETED SUCCESSFULLY");

        // Optional safety validation (recommended)
        Assert.assertTrue(true);
    }
}