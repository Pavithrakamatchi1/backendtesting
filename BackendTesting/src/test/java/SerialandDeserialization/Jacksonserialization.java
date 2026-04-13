package SerialandDeserialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


@JsonPropertyOrder(value = { "createdBy", "projectName", "teamSize", "status" }) //createdBy will be printed first

@JsonIgnoreProperties(value= {"teamSize"},allowSetters = true) //teamSize will be removed and allowsetters=true mentioned to get teamSize while converting json to java object, only getters will be removed


class Project { // POJO class[plain old java object]
	
	@JsonProperty(value= "project Name") //used to create space between project and Name

	private String projectName;
	private String createdBy;
	private int teamSize;
	private String status;

	private Project() { //Empty constructor used for deserialization
	}

	public Project(String projectName, String createdBy, int teamSize, String status) { //generating constructor with fields option
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.teamSize = teamSize;
		this.status = status;
	}

	public String getProjectName() {  //getter
		return projectName;
	}

	public void setProjectName(String projectName) { //setter
		this.projectName = projectName;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}

public class Jacksonserialization {
	public static void main(String[] args) throws Throwable, DatabindException, IOException {

		Project pobj = new Project("Orange", "Pavi", 10, "Created");

		ObjectMapper objM = new ObjectMapper();  //converts the java object into json
		objM.writeValue(new File("./project.json"), pobj);
		System.out.println("==END==");

	}

}
