package encryption;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class UpdatepayrollinfousingEncryptandDecrypt {
	
	@Test
	public void updatepayroll() throws Throwable {
		EncdecUtility ed=new EncdecUtility();
		String jBody="{ \"employee\": { \"empId\":\"NH_0013\", \"designation\": \"string\", \"dob\": \"dd/MM/yyyy\", \"email\": \"string\", \"empName\": \"string\", \"experience\": 0, \"mobileNo\": \"string\", \"project\": \"string\", \"role\": \"string\", \"username\": “string” }, \"basicPlusVda\": 0, \"hra\": 0, \"insurance\": 0, \"lta\": 0, \"lwf\": 0, \"netPay\": 2000, \"payroll_id\": 0, \"pf\": 0, \"pt\": 0, \"stat_bonus\": 0}";
		
		String jreqBody=ed.encrypt(jBody, "Ac03tEam@j!tu_#1");
		System.out.println(jreqBody);
		String finalRequestBody =
		        "{ \"data\": \"" + jreqBody + "\" }";
		
		Response resp= given()
		        .contentType("application/json")
                .body(finalRequestBody)
				.when()
				.put("http://49.249.28.218:8091/payroll");
		         resp.then().log().all();
		        
		         String responseBody = resp.getBody().asString();

		             String decrypted = ed.decrypt(responseBody, "Ac03tEam@j!tu_#1");
		             System.out.println("Decrypted Response: " + decrypted);
	}
	
	

}
