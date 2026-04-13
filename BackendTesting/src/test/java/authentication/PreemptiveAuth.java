package authentication;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class PreemptiveAuth {
	@Test
	public void basicauthorization() {
		given()
		.auth().preemptive().basic("postman", "password") //username and password will not be encrypted to provide easy access
	    .log().all()//credentials will be sent in the first req itself so time saving
	    
		.when()
		.get("https://postman-echo.com/basic-auth")


		
		.then()
		.assertThat().statusCode(200)
		.log().all();
	}
}
