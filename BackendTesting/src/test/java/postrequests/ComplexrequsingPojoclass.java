package postrequests;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoclass.utility.Projecctpojo;

public class ComplexrequsingPojoclass {
	@Test
	public void postDataatoserver() {
		
		
		Random random=new Random();
		int randomint=random.nextInt(5000);  //used to generate random numbers
		
		//create an object to pojo class

		
		Projecctpojo pobj=new Projecctpojo("pink_" +randomint,"Created","Pavi",0); //Projecctpojo inherited from pojoutility
	
	
	given()			
    .contentType(ContentType.JSON).
	body(pobj)
	
	.when()
	.post("http://49.249.28.218:8091/addProject")


	
	.then()
	.assertThat().statusCode(201)
	.log().all();

	}
}
