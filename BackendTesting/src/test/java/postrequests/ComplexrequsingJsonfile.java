package postrequests;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class ComplexrequsingJsonfile {
	
	@Test
	public void postDataatoserver() {
	
	File fobj=new File("./jsonfile.json");
	
	given()			
    .contentType(ContentType.JSON).
	body(fobj)
	
	.when()
	.post("http://49.249.28.218:8091/addProject")


	
	.then()
	.assertThat().statusCode(201)
	.log().all();

	}
}
