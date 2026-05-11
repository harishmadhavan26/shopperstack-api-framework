package specifications;

import io.restassured.builder.ResponseSpecBuilder;

import io.restassured.http.ContentType;

import io.restassured.specification.ResponseSpecification;

public class ResponseSpecs {

    public static ResponseSpecification responseSpec() {

        ResponseSpecBuilder builder =
        new ResponseSpecBuilder();

        builder.expectContentType(
        ContentType.JSON);

        return builder.build();
    }
}