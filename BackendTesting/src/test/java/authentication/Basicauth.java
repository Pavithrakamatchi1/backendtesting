package authentication;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class Basicauth {
@Test
public void basicauthorization() {
	given()
	.auth().basic("postman", "password") //credentials will be encoded.less safe it can be hacked if they know decoding
    .log().all()//time consuming..becoz second request only sending credentials after server sends unauthorised status.
    
	.when()
	.get("https://postman-echo.com/basic-auth")


	
	.then()
	.assertThat().statusCode(200)
	.log().all();
}
}
