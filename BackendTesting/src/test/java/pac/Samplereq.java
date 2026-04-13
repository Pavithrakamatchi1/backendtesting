package pac;


	import org.testng.annotations.Test;

	import io.restassured.RestAssured;
	import io.restassured.response.Response;

	public class Samplereq {		
		@Test
		public void sampleGetRequest() {

			Response resp=RestAssured.get("https://petstore.swagger.io/v2/pet/9223372036854775807"); //restassured is the superclass for all the classes
			System.out.println(resp.prettyPrint());
		}

	}


