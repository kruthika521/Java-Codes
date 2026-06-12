package HandlingFile;

import java.io.*;

public class Fileprogram1 {
	public static void main(String[] args) throws FileNotFoundException,IOException {
		String p1 = "C:\\AdvanceJava\\input.txt";
		String p2 = "C:\\AdvanceJava\\output.txt";
		FileInputStream fis = new FileInputStream(p1);
		int temp;
		FileOutputStream fos = new FileOutputStream(p2);
		while ((temp=fis.read())!=-1) {
			fos.write(temp);
		}
		fos.close();
		fis.close();
	}

}
