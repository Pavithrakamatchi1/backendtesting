package crudwithoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Putmethod { //put method is used to modify the all details only ..if you give only specific field it will remove all the values expect the given one.
	@Test
	public void postdatatoserver() {
		JSONObject jobj=new JSONObject();
		
		jobj.put("createdBy","Pavithra");
		jobj.put("projectName", "Rest1");
		jobj.put("teamSize", 0);
		jobj.put("status", "Created");		
		
		RequestSpecification req=RestAssured.given(); //given is used to create request body
		req.contentType(ContentType.JSON);
		req.body(jobj.toJSONString());
		
		Response resp=req.put("http://49.249.28.218:8091/project/NH_PROJ_037");


		System.out.println(resp.asString()); //to print the response body details
		
		resp.then().assertThat().statusCode(200);
		resp.then().log().all();

	}

}
