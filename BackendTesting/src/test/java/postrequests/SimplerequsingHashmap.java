package postrequests;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class SimplerequsingHashmap {
	@Test
	public void postdatatoserver() {
		
		HashMap<String, Object> map=new HashMap(); //hashmap contains key value pair, key=string,value=object(it will accept both string and int)
		
		map.put("createdBy","Pavithra");
		map.put("projectName", "Restmap");
		map.put("teamSize", 0);
		map.put("status", "Created");
		
        given()			
        .contentType(ContentType.JSON).
		body(map)
		
		.when()
		.post("http://49.249.28.218:8091/addProject")


		
		.then()
		.assertThat().statusCode(201)
		.log().all();

	}
}
