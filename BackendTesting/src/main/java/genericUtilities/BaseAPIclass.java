package genericUtilities;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import static io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseAPIclass {
	
	public DatabaseUtility dLib = new DatabaseUtility();
	public Javautility jLib = new Javautility();
	public Fileutility fLib = new Fileutility();
	public static RequestSpecification reqobj;
	public static ResponseSpecification resobj;
	
	@BeforeSuite
	public void configBS() throws Throwable {
        dLib.getDbconnection();
        
        RequestSpecBuilder builder=new RequestSpecBuilder();
        builder.setContentType(ContentType.JSON);
        //builder.setAuth(basic("username","password"));
        //builder.addHeader("", "");
        builder.setBaseUri(fLib.getDatafrompropertiesfile("BASEUri"));
        reqobj=builder.build();
        
        ResponseSpecBuilder resBuilder=new ResponseSpecBuilder();
        resBuilder.expectContentType(ContentType.JSON);
        resobj=resBuilder.build();
	}
	@AfterSuite
	public void configAS() throws Throwable {
		dLib.closeDbconnection();
	} 
}
