package SerialandDeserialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;

public class Deserialization {

	public static void main(String[] args) throws Throwable {
       FileInputStream input=new FileInputStream("./f.txt");
       
       ObjectInputStream objin=new ObjectInputStream(input); //convert binary value to java object
       NFSGame userobj=(NFSGame)objin.readObject(); //downcasting is needed because it returns object.this Object is actually an NFSGame.
       
       System.out.println(userobj.name);//downcasting is used to access the members of nfsgame(parent class)
       System.out.println(userobj.level);
       System.out.println(userobj.score);
       System.out.println(userobj.life);
	}

}
