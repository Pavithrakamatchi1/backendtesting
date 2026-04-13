package datadriventesting;

import static io.restassured.RestAssured.given;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtilities.ExcelUtility;
import io.restassured.http.ContentType;

public class AddmultipleprojectsusingExcelutility {
	@Test(dataProvider="getData")
	public void sampleTest(String projectName,String status) {
		String reqBody="{\r\n"
				+ "  \"createdBy\": \"string\",\r\n"
				+ "  \"projectName\": \""+projectName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		given()
		.contentType(ContentType.JSON)
		.body(reqBody)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.log().all();
	}
	@DataProvider
	public Object[][] getData() throws Throwable {
		
		ExcelUtility eLib=new ExcelUtility();
		int rowcount=eLib.getRowcount("Sheet3");
		int columncount=eLib.getColumncount("Sheet3");
		Object[][] objarr=new Object[rowcount][columncount];
		
		for(int i=0;i<rowcount;i++) {
			
			for(int j=0;j<columncount;j++) {

			objarr[i][j]=eLib.getDatafromexcel("Sheet3", i+1, j);//i+1==>1st row will be the heading..so we are starting from second row(i+1)

		}
		}
		return objarr;

	}

}