package CollectMethod;

import java.util.ArrayList;

public class MapEx_2 {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("ram charan");
		al.add("NTR");
		al.add("Upendra");
		al.add("Nani");
		al.add("Sai Pallavi");
		System.out.println("------------------");
		ArrayList<String> res = new ArrayList<String>();
		for(int i=0;i<al.size();i++) {
			res.add(al.get(i).toUpperCase());
		}
		System.out.println(res);
	}

}
