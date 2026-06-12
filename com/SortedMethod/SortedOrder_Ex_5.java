package SortedMethod;

import java.util.ArrayList;
import java.util.Collections;

public class SortedOrder_Ex_5 {
	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("ram charan");
		al.add("NTR");
		al.add("Upendra");
		al.add("Nani");
		al.add("Sai Pallavi");
		System.out.println(al);
		System.out.println("------------------");
		Collections.sort(al);
		System.out.println(al);
	}

}
