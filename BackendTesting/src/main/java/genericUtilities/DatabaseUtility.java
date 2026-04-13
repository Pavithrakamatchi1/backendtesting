package genericUtilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class DatabaseUtility {
	static ResultSet result;
	static Connection conn;
	Fileutility fLib=new Fileutility();
	
	
	public void getDbconnection() throws Throwable {
		
		try {
			//com.mysql.jdbc.Driver driver=new com.mysql.jdbc.Driver();
			//DriverManager.registerDriver(driver);
			
			 conn=DriverManager.getConnection(fLib.getDatafrompropertiesfile("DBurl"),fLib.getDatafrompropertiesfile("DB_Username"),fLib.getDatafrompropertiesfile("DB_Password"));
	         System.out.println("Database connection successful");

		}catch(Exception e) {
	        System.out.println("Database connection FAILED");

			e.printStackTrace();

	}
}
	public void closeDbconnection() throws Throwable {
	
		conn.close();
        System.out.println("Database connection closed");

	
	}
	public boolean executeselectqueryverifyandGetdata(String query,int columnIndex, String expectedData) throws Throwable {
		boolean flag=false;
	
	
		 result = conn.createStatement().executeQuery(query);
		
		 while(result.next()) {
			 if(result.getString(columnIndex).equals(expectedData)) {
				 flag=true;
				 break;
			 }
		 }
		 if(flag) {
			 System.out.println(expectedData + "Data verified in database table");
			 return true;
		 }else {
			 System.out.println(columnIndex + "Data is not verified in database table");
			 return false;
		 }
	
	}
	public int executeNonselectquery(String query) {
		int result=0;
		try {
			java.sql.Statement stat=conn.createStatement();
			result=stat.executeUpdate(query);
		}catch(Exception e) {
			}
		return result;
		}
	}