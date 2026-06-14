package CountMethod;

import java.util.ArrayList;

public class Streams_With_Count {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("ram charan");
		al.add("NTR");
		al.add("Upendra");
		al.add("Nani");
		al.add("Sai Pallavi");
		System.out.println(al);
		long count = al.stream().filter(s -> s.length()==5).count();
		System.out.println(count);
	}

}
