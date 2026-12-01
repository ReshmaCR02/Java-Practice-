package practice_prog;

public class Swappingnumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//method 1
		/*int a = 10;
		int b = 100;
		int c = a;
		a = b;
		b = c;
		System.out.println("a= "+a);
		System.out.println("b= "+b);*/
		
		//method 2 - without using third variable
		int a =10;
		int b=100;
		a = a+b;
		b = a-b;
		a = a-b;
		System.out.println("a= "+a);
		System.out.println("b= "+b);
	}

}
