package specifications;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecs {

    public static RequestSpecification requestSpec() {

    	return new RequestSpecBuilder()
    	        .setBaseUri("https://www.shoppersstack.com/shopping")
    	        .setContentType(ContentType.JSON)
    	        .setAccept(ContentType.JSON)
    	        .setRelaxedHTTPSValidation()
    	        .build();
    }
}