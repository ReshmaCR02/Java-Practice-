package practice_prog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Arraylistexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list1 = new ArrayList<String>();
		list1.add("John");
		list1.add("Gaby");
		
		List<String> list2 = new ArrayList<String>();
		list2.addAll(list1);
		System.out.println(list2);
		Collections.sort(list2);
		System.out.println(list2);
	}

}
