package parameterTypes;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class Formparameter {
	@Test
	public void sampleTest() {
		given()
		.formParam("projectId", "NH_PROJ_247")
		.log().all()
		.when()
		.post("http://49.249.28.218:8091/project")
		.then()
		.log().all();
	}

}
