package crudwithoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Postmethod {

	@Test
	public void postdatatoserver() {
		JSONObject jobj=new JSONObject();
		
		jobj.put("createdBy","Pavithra");
		jobj.put("projectName", "Rest");
		jobj.put("teamSize", 0);
		jobj.put("status", "Created");
		
		RequestSpecification req=RestAssured.given(); //given is used to create request body
		req.contentType(ContentType.JSON);
		req.body(jobj.toJSONString());
		
		Response resp=req.post("http://49.249.28.218:8091/addProject");


		System.out.println(resp.asString()); //to print the response body details
		
		resp.then().assertThat().statusCode(201);
		resp.then().log().all();

	}
}
