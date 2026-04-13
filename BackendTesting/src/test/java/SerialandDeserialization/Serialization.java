package SerialandDeserialization;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable {//Serializable → marks class as serializable(This object is allowed to be converted into a byte stream."
// Without this → NotSerializableException)
	String name;
	int level;
	long score;
	int life;
	public NFSGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
	
}
public class Serialization {
	public static void main(String[] args) throws Throwable {
		
		NFSGame userobj=new NFSGame("pavi",10,5000,2);
		FileOutputStream fileout=new FileOutputStream("./f.txt"); //opens in write mode
		
		ObjectOutputStream objout=new ObjectOutputStream(fileout); //creates object
		objout.writeObject(userobj);////it will convert the java obj into binary value
		System.out.println(objout);
		
}
}
