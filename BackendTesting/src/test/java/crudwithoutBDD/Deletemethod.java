package crudwithoutBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Deletemethod {
	@Test
	public void deletedata() {
	
	Response resp=RestAssured.delete("http://49.249.28.218:8091/project/NH_PROJ_037");


	System.out.println(resp.asString()); //to print the response body details
	
	resp.then().assertThat().statusCode(204);
	resp.then().log().all();

	}
}
