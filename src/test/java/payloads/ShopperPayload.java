package payloads;

import pojo.LoginPojo;
import pojo.ShopperPojo;
import utils.TokenManager;

public class ShopperPayload {

    public static ShopperPojo registerPayload() {

        ShopperPojo shopper =
        new ShopperPojo();

        String dynamicEmail =
        "harish"+
        System.currentTimeMillis()+
        "@gmail.com";

        shopper.setCity("Chennai");
        shopper.setCountry("India");
        shopper.setEmail(dynamicEmail);
        shopper.setFirstName("Harish");
        shopper.setGender("MALE");
        shopper.setLastName("Madhavan");
        shopper.setPassword("Test@123");
        shopper.setPhone(9876543210L);
        shopper.setState("Tamil Nadu");
        shopper.setZoneId("ALPHA");

        // store globally

        TokenManager.email =
        dynamicEmail;

        TokenManager.password =
        "Test@123";

        return shopper;
    }

    public static LoginPojo loginPayload() {

        LoginPojo login =
        new LoginPojo();

        login.setEmail(
        TokenManager.email);

        login.setPassword(
        TokenManager.password);

        login.setRole("SHOPPER");

        return login;
    }
}