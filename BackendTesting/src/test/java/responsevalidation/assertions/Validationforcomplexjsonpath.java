package responsevalidation.assertions;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class Validationforcomplexjsonpath {
@Test
	
	public void verifyheader() {
		
		Response resp=given().get("http://49.249.28.218:8091/projects-paginated");
		resp.then().log().all();
		
		List<String> list= JsonPath.read(resp.asString(), ".content[*].projectName");//provide all project names available in content tag
		System.out.println(list);
		
		for(String data:list) {
			System.out.println(data);
		}
		List<String> list1=JsonPath.read(resp.asString(), ".content[*].[?(@.projectName=='ABB_4587xz')].projectId"); //provide the project id of the project name='ABB=3452'
		String actProjectId=list1.get(0);
		
		Assert.assertEquals(actProjectId, "NH_PROJ_893");
}
}
