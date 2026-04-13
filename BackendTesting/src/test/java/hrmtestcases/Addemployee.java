package hrmtestcases;

import static io.restassured.RestAssured.*;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import pojoclass.utility.Employeepojo;
import pojoclass.utility.Projecctpojo;

public class Addemployee {

	@Test
	public void addEmployee() throws SQLException {

		Random random = new Random();
		int randomint = random.nextInt(5000); // used to generate random numbers

		// create an object to pojo class

		// Api 1==add project in server
		String projectname = "pink_" + randomint;
		String username = "user_" + randomint;

		Projecctpojo pobj = new Projecctpojo(projectname, "Created", "Pavi", 0); // Projecctpojo inherited from
																					// pojoutility

		given().contentType(ContentType.JSON).body(pobj)

				.when().post("http://49.249.28.218:8091/addProject")

				.then()

				.log().all();

//Api2 =Add an employee

		Employeepojo empobj = new Employeepojo("Architect", "24/04/1983", "pavi@gmail.com", username, 18, "9803452678",
				projectname, "ROLE_EMPLOYEE", username);

		given().contentType(ContentType.JSON).body(empobj)

				.when().post("http://49.249.28.218:8091/employees")

				.then().assertThat().statusCode(201).assertThat().contentType(ContentType.JSON).and()
				.time(Matchers.lessThan(3000L)).log().all();

		// verify the projectname in DB layer
		boolean flag = false;
		Driver driverref = new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driverref);

		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3306/ninza_hrm", "root@%", "root");
		ResultSet result = conn.createStatement().executeQuery("select * from employee");
		while (result.next()) {
			if (result.getString(5).equals(username)) {
				flag = true;
				break;
			}
		}
		conn.close();
		Assert.assertTrue(flag, "Employee in DB is not verified");
	}

	@Test
	public void addEmployeewithoutemail() throws SQLException {

		Random random = new Random();
		int randomint = random.nextInt(5000); // used to generate random numbers

		// create an object to pojo class

		// Api 1==add project in server
		String projectname = "pink_" + randomint;
		String username = "user_" + randomint;

		Projecctpojo pobj = new Projecctpojo(projectname, "Created", "Pavi", 0); // Projecctpojo inherited from
																					// pojoutility

		given().contentType(ContentType.JSON).body(pobj)

				.when().post("http://49.249.28.218:8091/addProject")

				.then()

				.log().all();

//Api2 =Add an employee

		Employeepojo empobj = new Employeepojo("Architect", "24/04/1983", "", username, 18, "9803452678", projectname,
				"ROLE_EMPLOYEE", username);

		given().contentType(ContentType.JSON).body(empobj)

				.when().post("http://49.249.28.218:8091/employees")

				.then().assertThat().statusCode(500).assertThat().contentType(ContentType.JSON).and()
				.time(Matchers.lessThan(3000L)).log().all();
	}

}