package crudwithBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Patchmethod { //put method is used to modify the all details only ..if you give only specific field it will remove all the values expect the given one.
	@Test
	public void postdatatoserver() {
		JSONObject jobj=new JSONObject();
		
		
		jobj.put("projectName", "RestAPI1");
		
		given()
		.contentType(ContentType.JSON)
		.body(jobj.toJSONString()).
		
		when()
		.patch("http://49.249.28.218:8091/project/NH_PROJ_046").


		
		then()
		.assertThat().statusCode(200)
        .log().all();

	}

}
