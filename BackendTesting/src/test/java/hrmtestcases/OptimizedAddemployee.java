package hrmtestcases;

import static io.restassured.RestAssured.*;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;
import genericUtilities.BaseAPIclass;
import genericUtilities.IEndpoint;
import pojoclass.utility.Employeepojo;
import pojoclass.utility.Projecctpojo;

public class OptimizedAddemployee extends BaseAPIclass {

	@Test
	public void addEmployee() throws Throwable {

		// create an object to pojo class

		// Api 1==add project in server
		String projectname = "pink_" + jLib.getRandomnumber();
		String username = "user_" + jLib.getRandomnumber();

		Projecctpojo pobj = new Projecctpojo(projectname, "Created", "Pavi", 0); // Projecctpojo inherited from
																					// pojoutility

		given().spec(reqobj).body(pobj)

				.when().post(IEndpoint.ADDProj)

				.then()

				.spec(resobj)

				.log().all();

//Api2 =Add an employee

		Employeepojo empobj = new Employeepojo("Architect", "24/04/1983", "pavi@gmail.com", username, 18, "9803452678",
				projectname, "ROLE_EMPLOYEE", username);

		given().spec(reqobj).body(empobj)

				.when().post(IEndpoint.ADDEmp)

				.then().assertThat().statusCode(201).assertThat()

				.and().time(Matchers.lessThan(3000L)).spec(resobj).log().all();

		// verify the projectname in DB layer

		boolean flag = dLib.executeselectqueryverifyandGetdata("select*from employee", 5, username);
		Assert.assertTrue(flag, "Project in DB is not verified");
		Assert.assertTrue(flag, "Employee in DB is not verified");
	}

	@Test

	public void addEmployeewithoutemail() throws Throwable {

		// Api 1==add project in server
		String projectname = "pink_" + jLib.getRandomnumber();
		String username = "user_" + jLib.getRandomnumber();

		// create an object to pojo class

		Projecctpojo pobj = new Projecctpojo(projectname, "Created", "Pavi", 0); // Projecctpojo inherited from
																					// pojoutility

		given().spec(reqobj).body(pobj)

				.when().post(IEndpoint.ADDProj)

				.then()

				.spec(resobj)

				.log().all();

//Api2 =Add an employee without email address

		Employeepojo empobj = new Employeepojo("Architect", "24/04/1983", "", username, 18, "9803452678", projectname,
				"ROLE_EMPLOYEE", username);

		given().spec(reqobj).body(empobj)

				.when().post(IEndpoint.ADDEmp)

				.then().assertThat().statusCode(500)

			    .time(Matchers.lessThan(3000L))
			 	
			    .spec(resobj).log().all();
	}

}