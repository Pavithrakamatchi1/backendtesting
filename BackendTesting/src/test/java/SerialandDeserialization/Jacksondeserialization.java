package SerialandDeserialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Jacksondeserialization {
	public static void main(String[] args) throws Throwable, DatabindException, IOException {
		
		ObjectMapper objM=new ObjectMapper();
		
		Project pobj=objM.readValue(new File("./project.json"), Project.class);//Project.class->Jackson must know what type of object to create from the JSON.
		
		System.out.println(pobj.getProjectName());
		System.out.println(pobj.getTeamSize());
		System.out.println(pobj.getCreatedBy());
        System.out.println(pobj.getStatus());

	}

}
