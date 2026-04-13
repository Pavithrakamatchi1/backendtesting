package parameterTypes;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class Paramparameter {
	@Test
	//it is acting as formparameter since we are using post(hiding the parameter in url)
	public void sampleTest() {
		given()
		.param("projectId", "NH_PROJ_247")
		.log().all()
		.when()
		.post("http://49.249.28.218:8091/project")
		.then()
		.log().all();
	}
	//it is acting as queryparameter since we are using get( the parameter is in url itself)

	public void sampleTest1() {
		given()
		.param("projectId", "NH_PROJ_247")
		.log().all()
		.when()
		.get("http://49.249.28.218:8091/project")
		.then()
		.log().all();
	}
}


