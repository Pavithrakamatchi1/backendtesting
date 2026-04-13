package crudwithoutBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Getmethod {
	@Test
	public void getdatafromserver() {
		Response resp=RestAssured.get("http://49.249.28.218:8091/projects");
		resp.then().assertThat().statusCode(200);//validate the status code
		resp.then().log().all(); //show the full log
	}

}
