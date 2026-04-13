package requestchaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.Employeepojo;
import pojoclass.utility.Projecctpojo;

public class Addemployee {
	@Test
	public void postDataatoserver() {
		
		
		Random random=new Random();
		int randomint=random.nextInt(5000);  //used to generate random numbers
		
		//create an object to pojo class

		//Api 1==add project in server
		
		Projecctpojo pobj=new Projecctpojo("pink_"+ randomint,"Created","Pavi",0); //Projecctpojo inherited from pojoutility
	
	
	Response resp=  given()			
    .contentType(ContentType.JSON).
	body(pobj)
	
	.when()
	.post("http://49.249.28.218:8091/addProject");


	
	resp.then()
	.assertThat().statusCode(201)
	.log().all();

	//capture project name from the response
	String projName=resp.jsonPath().get("projectName");
	System.out.println(projName);
	
	//Api2 =Add an employee
	
	Employeepojo empobj=new Employeepojo("Architect", "24/04/1983", "pavi@gmail.com", "user_"+randomint, 18, "9803452678", projName, "ROLE_EMPLOYEE", "user_"+randomint);
	
	given()			
    .contentType(ContentType.JSON).
	body(empobj)
	
	.when()
	.post("http://49.249.28.218:8091/employees");


	resp.then()
	.assertThat().statusCode(201)
	.log().all();
	
}
}