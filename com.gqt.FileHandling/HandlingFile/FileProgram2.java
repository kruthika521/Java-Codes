package HandlingFile;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileProgram2 {
public static void main(String[] args) throws IOException {
			String p1 = "C:\\AdvanceJava\\iinput.txt";
			String p2 = "C:\\AdvanceJava\\ooutput.txt";
			FileReader fr = new FileReader(p1);
			int temp;
			FileWriter fw = new FileWriter(p2);
			while ((temp=fr.read())!=-1) {
				fw.write(temp);
			}
			fw.close();
			fr.close();
		}

	}


