package authentication;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class DigestiveAuth {
	@Test
	public void basicauthorization() {
		given()
		.auth().digest("postman", "password")//credentials will be encoded with encryption so that it wont be hacked
	    .log().all()
	    
		.when()
		.get("https://postman-echo.com/basic-auth")


		
		.then()
		.assertThat().statusCode(200)
		.log().all();
	}
}
