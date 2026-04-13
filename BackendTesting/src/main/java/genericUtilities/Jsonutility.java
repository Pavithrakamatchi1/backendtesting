package genericUtilities;

import java.util.List;

import com.jayway.jsonpath.JsonPath;
import static io.restassured.RestAssured.*;

import io.restassured.response.Response;

public class Jsonutility {
	Fileutility fLib=new Fileutility();
	
 public String getDataonJsonPath(Response resp,String jsonXpath) {
	 List<Object>list=JsonPath.read(resp.asString(), jsonXpath);
	 return list.get(0).toString();
 } 
	 
public String getDataonXpathPath(Response resp,String xmlXpath) {
	
      return resp.xmlPath().get(xmlXpath);
	 
 }

public boolean VerifyDataonJsonPath(Response resp,String jsonXpath,String expectedData) {
	List<String>list=JsonPath.read(resp.asString(), jsonXpath);
	boolean flag=false;
	for(String str: list) {
		if(str.equals(expectedData)) {
			System.out.println(expectedData+"is available=PASS");
			flag=true;
			}
		}
	if(flag==false) {
		System.out.println(expectedData+"is not available=FAIL");

	}
	return flag;
}

public String getAccessToken() throws Throwable {
	Response resp= given()
			.formParam("client_id",fLib.getDatafrompropertiesfile("ClientID"))
			.formParam("client-secret",fLib.getDatafrompropertiesfile("ClientSecret"))
			.formParam("grant_type","client_credentials")
			.when() 
			.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
	resp.then()
	.log().all();
	//capture data from the response
	String token=resp.jsonPath().get("access_token");
	return token;
}
}