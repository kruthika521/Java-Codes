package CountMethod;

import java.util.ArrayList;

public class CountEx_3 {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("ram charan");
		al.add("NTR");
		al.add("Upendra");
		al.add("Nani");
		al.add("Sai Pallavi");
		System.out.println(al);
		System.out.println("------------------");
		int count = 0;
		for(int i=0;i<al.size();i++) {
			if(al.get(i).length()==5) {
				count++;
			}
		}
		System.out.println(count);
	}

}
