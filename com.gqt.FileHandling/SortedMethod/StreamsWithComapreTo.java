package SortedMethod;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsWithComapreTo {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("ram charan");
		al.add("NTR");
		al.add("Upendra");
		al.add("Nani");
		al.add("Sai Pallavi");
		System.out.println(al);
		System.out.println("------------------");
		List<String> res = al.stream().sorted((s1,s2) -> s1.compareTo(s2)).collect(Collectors.toList());
		System.out.println(res);
	}

}
