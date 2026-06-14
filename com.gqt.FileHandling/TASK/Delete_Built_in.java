package TASK;

import java.io.File;
import java.io.IOException;

public class Delete_Built_in {

	public static void main(String[] args) throws IOException {
		
		String p1 = "C:\\AdvanceJava\\iinput.txt";
		File f1 = new File(p1);
		f1.createNewFile();
		
		System.out.println(f1.delete());
		
		
	}

}
