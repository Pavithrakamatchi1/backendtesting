package responsevalidation.assertions;

import static io.restassured.RestAssured.given;

import java.util.concurrent.TimeUnit;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class ValidationforResponsetime {
@Test
	
	public void verifyheader() {
		
		Response resp=given().get("http://49.249.28.218:8091/projects");
		resp.then().log().all();
		
		long timetaken=resp.time();//default it will print in milliseconds
		long timetakensec=resp.timeIn(TimeUnit.SECONDS); //print the time in seconds
		
		System.out.println(timetaken);
		System.out.println(timetakensec);
		
		resp.then().assertThat().time(Matchers.lessThan(900L));//L denotes long datatype
		resp.then().assertThat().time(Matchers.greaterThan(300L));
		resp.then().assertThat().time(Matchers.both(Matchers.lessThan(900L)).and(Matchers.greaterThan(300L)));


}
}