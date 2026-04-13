package parameterTypes;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
public class Pathparameter {
	
	@Test
	public void sampleTest() {
		given()
		.pathParam("projectId", "NH_PROJ_037")
		.when()
		.get("http://49.249.28.218:8091/project/{projectId}")
		.then()
		.log().all();
	}

}
