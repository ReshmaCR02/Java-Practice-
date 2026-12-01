package practice_prog;

public class Forloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    /*int i = 8;
    for(i=0;i<=8;i++) {
    	System.out.println(i);
    }*/
    for(int i = 10; i<=40; i = i+10) {
    	if(i==30) {
    	continue;
    	}
    System.out.println(i);
	}
}
}