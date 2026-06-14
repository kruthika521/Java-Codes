package SerializationDeserialization;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricketer1 implements Serializable{
	String name;
	String country;
	transient int runs;
	int wickets;
	transient int catches;
	
	public Cricketer1(String name,String country,int runs,int wickets,int catches) {
		super();
		this.name=name;
		this.country=country;
		this.runs = runs;
		this.wickets=wickets;
		this.catches=catches;
	}
	
	void display() {
		System.out.println(name);
		System.out.println(country);
		System.out.println(runs);
		System.out.println(wickets);
		System.out.println(catches);
	}
}
public class SelectiveSerialization {
	public static void main(String[] args) throws IOException, ClassNotFoundException{
		Cricketer c1 = new Cricketer("rohit","IND",17000,30,400);
		c1.display();
		String p1 = "C:\\AdvanceJava\\CricketerSecure.txt";
		FileOutputStream fos = new FileOutputStream(p1);
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(c1);
		
	}

}