package MinMaxMethod;

import java.util.ArrayList;

public class MinMaxWithInteger {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("35");
		al.add("67");
		al.add("78");
		al.add("100");
		al.add("240");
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
