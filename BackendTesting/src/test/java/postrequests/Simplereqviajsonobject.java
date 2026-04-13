package postrequests;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Simplereqviajsonobject {
	
	@Test
	public void postdatatoserver() {
		JSONObject jobj=new JSONObject();
		
		jobj.put("createdBy","Pavithra");
		jobj.put("projectName", "Restpost");
		jobj.put("teamSize", 0);
		jobj.put("status", "Created");
		
        given()			
        .contentType(ContentType.JSON).
		body(jobj.toJSONString())
		
		.when()
		.post("http://49.249.28.218:8091/addProject")


		
		.then()
		.assertThat().statusCode(201)
		.log().all();

	}

}
