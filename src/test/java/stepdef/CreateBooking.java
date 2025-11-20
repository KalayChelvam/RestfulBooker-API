package stepdef;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojo.CreateBookingResponse;
import utils.SpecBuilders;

import static io.restassured.RestAssured.*;

import org.testng.Assert;

import builders.BookingBuilder;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CreateBooking {
	
	//Create Booking
	RequestSpecification createBookingRequest;
	Response createBookingResponse;
	String createBookingValidation;
	CreateBookingResponse createBookingOutput;
	
	String inputFirstname;
	String inputLastname;
	
	@Given("prepare payload to create booking with {string} {string} {int} {string} {string} {string} {string}")
	public void prepare_payload_to_create_booking_with(String firstname, String lastname, int totalprice, String depositpaid, String checkin, String checkout, String additionalneeds) {
		
		inputFirstname = firstname;
		inputLastname = lastname;
		
		boolean depositpaidBool = Boolean.parseBoolean(depositpaid);
		
		createBookingRequest = given().log().all()
				.spec(SpecBuilders.requestSpecBuilder())
				.body(BookingBuilder.createBooking(firstname, lastname, totalprice, depositpaidBool, checkin, checkout, additionalneeds));

	}
	@When("using enpoint {string} and httpmethod {string}")
	public void using_enpoint_and_httpmethod(String endPoint, String httpMethod) {
		
		if(httpMethod.equalsIgnoreCase("POST")) { createBookingResponse = createBookingRequest.when().post(endPoint); }
		else if (httpMethod.equalsIgnoreCase("PUT")) { createBookingResponse = createBookingRequest.when().put(endPoint); }
		else if (httpMethod.equalsIgnoreCase("DELETE")) { createBookingResponse = createBookingRequest.when().delete(endPoint); }
		else if (httpMethod.equalsIgnoreCase("GET")) { createBookingResponse = createBookingRequest.when().get(endPoint); }
		else { throw new RuntimeException("httpMethod is not matching " +httpMethod); }
	}
	@Then("get the bookingID")
	public void get_the_booking_id() {
		createBookingOutput = createBookingResponse.then()
				.spec(SpecBuilders.responseSpecBuilder())
				.extract().response().as(CreateBookingResponse.class);
		
		int bookingID = createBookingOutput.getBookingid();
		System.out.println(bookingID);

	}
	@Then("validate the firstname and lastname from response")
	public void validate_the_firstname_and_lastname_from_response() {
		
		Assert.assertEquals(createBookingOutput.getBooking().getFirstname(), inputFirstname);
		
	}
	
	@Then("validate the create booking schema {string}")
	public void validate_the_create_booking_schema(String schemaFile) {
	    
		createBookingResponse.then().assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaFile));
	}

}
