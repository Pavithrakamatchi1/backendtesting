package datamocking;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class Paymentforcreditcard {
	@Test
	public void sampletest() { //To run this program Credircard program should be run first..after you got ---running-- in console
		//need to run this program..
		String body="{\r\n"
				+ "\"creditcard\":\"1234567891234\",\r\n"
				+ "\"cvv\":\"123\",\r\n"
				+ "\"cardName\":\"pavi\"\r\n"
				+ "}";
		
		given()
		.contentType(ContentType.JSON)
		.body(body)
		.when()
		.post("http://localhost:8889/credit-card")
		.then()
		.log().all();
	}

}
