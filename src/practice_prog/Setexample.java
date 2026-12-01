package practice_prog;

import java.util.HashSet;
import java.util.Iterator;

public class Setexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//hashset example
		HashSet<String> rollnum = new HashSet<>();
		rollnum.add("Z");
		rollnum.add("D");
		rollnum.add("R");
		rollnum.add("R");
		
		Iterator<String> itnum = rollnum.iterator();
		while(itnum.hasNext()) {
			System.out.println(itnum.next());
		}
		
	}

}
