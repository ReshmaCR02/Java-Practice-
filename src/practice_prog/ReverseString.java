package practice_prog;

import java.util.Scanner;

public class ReverseString {
	public static void main(String[] args) {
		//method 1
		/*String s = "Resh";
		String reversed ="";
		for(int i =s.length()-1;i>=0;i--) {
			reversed +=s.charAt(i);
		}
		System.out.println(reversed);*/
		
		//method 2 - using StringBuffer
		/*String s = "Resh";
		StringBuffer sb = new StringBuffer(s);
		System.out.println(sb.reverse());*/
		
		//method 3 - using StringBuilder
		/*String s = "Resh";
		StringBuilder sb1 = new StringBuilder(s);
		System.out.println(sb1.reverse());*/
		
		//method 4
		/*Scanner inp = new Scanner(System.in);
		String a =  inp.nextLine();	
		String reversed ="";
		for(int i = a.length()-1;i>=0;i--) {
			reversed+=a.charAt(i);
		}
		System.out.println(reversed);*/
		
		//method 5 - Convert String to Character Array and Reverse
		String s = "Resh";
		char[] c = s.toCharArray();
		for(int i=c.length-1;i>=0;i--) {
			System.out.print(c[i]);
		}
		}

}
