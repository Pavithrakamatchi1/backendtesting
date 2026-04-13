package crudwithBDD;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class Getmethod {
	@Test
	public void getdata() {
		when() 
		.get("http://49.249.28.218:8091/projects")
		.then()
		.assertThat().statusCode(200)
		.log().all();
	}
	

}
