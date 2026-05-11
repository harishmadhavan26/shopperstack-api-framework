package endpoints;

public interface APIEndPoints {

    String REGISTER =
    "/shoppers";

    String LOGIN =
    "/users/login";

    String GET_SHOPPER =
    "/shoppers/{shopperId}";

    String UPDATE_SHOPPER =
    "/shoppers/{shopperId}";

    String ADD_ADDRESS =
    "/shoppers/{shopperId}/address";

    String GET_ALL_ADDRESS =
    "/shoppers/{shopperId}/address";

    String GET_ADDRESS =
    "/shoppers/{shopperId}/address/{addressId}";

    String UPDATE_ADDRESS =
    "/shoppers/{shopperId}/address/{addressId}";

    String DELETE_ADDRESS =
    "/shoppers/{shopperId}/address/{addressId}";
}