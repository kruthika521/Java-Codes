package MinMaxMethod;

import java.util.ArrayList;

public class MinMaxWithStream {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("ram charan");
		al.add("NTR");
		al.add("Upendra");
		al.add("Nani");
		al.add("Sai Pallavi");
		System.out.println(al);
		System.out.println("------------------");
		String min = al.stream().min((s1,s2) -> s1.compareTo(s2)).get();
		System.out.println("the min valued string is = "+min);
		System.out.println("----------------");
		String max = al.stream().max((s1,s2) -> s1.compareTo(s2)).get();
		System.out.println("the max valued string is = "+max);
		System.out.println("-----------------");
	}

}
