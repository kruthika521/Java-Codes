package FileBuilt_in;

import java.io.File;
import java.io.IOException;

public class FileDifferentBuilt_in {
	public static void main(String[] args) throws IOException {
		
		String p1 = "C:\\AdvanceJava\\File1.txt";
		File f1 = new File(p1);
		f1.createNewFile();//create the file specified in the path
		
		System.out.println(f1.exists());//check if file the path is present or not
		System.out.println(f1.canExecute());//check if file is having the execute rights or not
		System.out.println(f1.canWrite());//check if the file is having the write access or not
		System.out.println(f1.canRead());//checks if the file is having read rights or not
		System.out.println(f1.getAbsoluteFile());//display file path
		System.out.println(f1.getCanonicalPath());//display the file path
		System.out.println(f1.getFreeSpace());//display the space unallocated in bytes
		System.out.println(f1.getName());//display the file name
		System.out.println(f1.getParent());//display the root path
		System.out.println(f1.getPath());//display the file path
		System.out.println(f1.getTotalSpace());//display the space available in bytes
		System.out.println(f1.getUsableSpace());//display the usable space
		System.out.println(f1.hashCode());//unique value in the file object
		System.out.println(f1.isAbsolute());//checks if it is an absolute path
		System.out.println(f1.isDirectory());//checks if the path points to directory
		System.out.println(f1.isFile());//checks is path points to the path
		System.out.println(f1.isHidden());//checks if the path ponits to hidden file
		
		File f2 = new File("C:\\AdvanceJava\\File1.txt");
		System.out.println(f2.isHidden());
		System.out.println(f1.lastModified());//last modified value in terms of long
		System.out.println(f1.length());//prints the total number of characters in the file
//		File f3 = new File("C:\\AdvanceJava\\File2.txt");
//		System.out.println(f1.renameTo(f3));
//		System.out.println(f1.exists());
	}

}
