package utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilders {
	
	public static RequestSpecification requestSpecBuilder() {
		
		return new RequestSpecBuilder().setBaseUri("https://restful-booker.herokuapp.com")
		.setContentType(ContentType.JSON).build();
	}
	
	public static ResponseSpecification responseSpecBuilder() {
		
		return new ResponseSpecBuilder().expectContentType(ContentType.JSON).expectStatusCode(200).build();
	}

}
