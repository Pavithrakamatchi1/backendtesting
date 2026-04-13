package hrmtestcases;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.Projecctpojo;
import static io.restassured.RestAssured.*;

public class Createproject {
	Projecctpojo pobj;
	String projectName;
	@Test
	public void addsingleproject() throws Throwable {
		//create an object to pojo class
		Random random=new Random();
		int ranNUm=random.nextInt(5000);
		
		String expmsg="Successfully Added";
		 projectName="ABB"+ranNUm;
		
		 pobj=new Projecctpojo(projectName,"Created","Pavi",0);
		
		//verify the projectname in API layer
		
	Response resp=	given()
		.contentType(ContentType.JSON)
		.body(pobj)
		.when()
		.post("http://49.249.28.218:8091/addProject");
	
		resp.then()
		.assertThat().statusCode(201)
		.assertThat().time(Matchers.lessThan(3000L))
		.assertThat().contentType(ContentType.JSON)
		.log().all();
		
		String actMsg=resp.jsonPath().get("msg");
		Assert.assertEquals(expmsg, actMsg);
		
		//verify the projectname in DB layer
		boolean flag=false;
		Driver driverref=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driverref);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3306/ninza_hrm","root@%","root");
		ResultSet result=conn.createStatement().executeQuery("select * from project");
		while(result.next()) {
			if(result.getString(4).equals(projectName)) {
				flag=true;
				break;
			}
		}
		conn.close();
		Assert.assertTrue(flag,"Project in DB is not verified");
	}
	
	@Test(dependsOnGroups = "addsingleproject")
	public void crfeateDuplicateProjectClass() { 
		//creating another project with same name
		given()
		.contentType(ContentType.JSON)
		.body(pobj)
		.when()
		.post("http://49.249.28.218:8091/addProject")
	
		.then()
		.assertThat().statusCode(409)
		.log().all();

}
}