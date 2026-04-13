package crudwithBDD;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class Deletemethod {
	@Test
	public void deletedata() {
	
	when()
	.delete("http://49.249.28.218:8091/project/NH_PROJ_046").


	
	then()
	.assertThat().statusCode(204)
	.log().all();

	}
}
