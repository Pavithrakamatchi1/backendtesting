package encryption;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class APIautoencoding {
@Test

public void apiencoding() {

	given()
	.auth().preemptive().basic("rmgyantra", "rmgy@9999")
	.log().all()
	.when()
	.get("http://49.249.28.218:8091/projects")
	.then()
	.log().all();
}
}
//console tab
//Headers:		Authorization=Basic cm1neWFudHJhOnJtZ3lAOTk5OQ==
//username and password encoded automatically without using any encode methods 