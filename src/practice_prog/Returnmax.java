package practice_prog;

public class Returnmax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int maxn= max(10,20);
     System.out.println(maxn);
	}

	static int max(int a,int b) {
		if(a>b)
		{
			return a;
		}
		else {
			return b;
		}
	}
}
