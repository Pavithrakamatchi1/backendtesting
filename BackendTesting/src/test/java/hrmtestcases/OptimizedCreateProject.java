package hrmtestcases;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import genericUtilities.BaseAPIclass;
import genericUtilities.IEndpoint;
import io.restassured.response.Response;
import pojoclass.utility.Projecctpojo;
import static io.restassured.RestAssured.*;

public class OptimizedCreateProject extends BaseAPIclass {

	Projecctpojo pobj;
	String projectName;

	@Test
	public void addsingleproject() throws Throwable {
		// create an object to pojo class


		String expmsg = "Successfully Added";
		projectName = "ABB" + jLib.getRandomnumber();

		pobj = new Projecctpojo(projectName, "Created", "Pavi", 0);

		// verify the projectname in API layer

		Response resp = given().spec(reqobj).body(pobj).when().post(IEndpoint.ADDProj);

		resp.then().assertThat().statusCode(201).assertThat().time(Matchers.lessThan(3000L)).assertThat()
				.spec(resobj).log().all();

		String actMsg = resp.jsonPath().get("msg");
		Assert.assertEquals(expmsg, actMsg);

		// verify the projectname in DB layer

		boolean flag = dLib.executeselectqueryverifyandGetdata("select * from project", 4, projectName);
		Assert.assertTrue(flag, "Project in DB is not verified");
	}

	@Test(dependsOnMethods = "addsingleproject")
	public void crfeateDuplicateProjectClass() throws Throwable {


		// creating another project with same name
		given().spec(reqobj).body(pobj)
		
		        .when().post(IEndpoint.ADDProj)

				.then().assertThat().statusCode(409).spec(resobj).log().all();

	}

}