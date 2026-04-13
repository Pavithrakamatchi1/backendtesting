package parameterTypes;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class Queryparameter {
	@Test
	public void sampleTest() {
		given()
		.queryParam("Status", "Created")
		.log().all()
		.when()
		.get("http://49.249.28.218:8091/project")
		.then().assertThat().statusCode(200).log().all();
	}

}
