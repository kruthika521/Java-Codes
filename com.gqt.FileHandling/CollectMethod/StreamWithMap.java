package CollectMethod;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamWithMap {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("ram charan");
		al.add("NTR");
		al.add("Upendra");
		al.add("Nani");
		al.add("Sai Pallavi");
		System.out.println("------------------");
		List<String> res = al.stream().map(s -> s.toUpperCase()).collect(Collectors.toList());
		System.out.println(res);
	}

}
