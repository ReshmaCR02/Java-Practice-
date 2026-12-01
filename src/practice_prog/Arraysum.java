package practice_prog;

import java.util.Scanner;

public class Arraysum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    /*int[] arr= {1,3,5,7};
    int sum=0;
    for(int x=0;x<arr.length;x++) {
    	sum=sum+arr[x];
    }
    System.out.println(sum);*/
		       Scanner scanner = new Scanner(System.in);
		       int length = scanner.nextInt();
		       int[] array =  new int[length];
		       for (int i = 0; i < length; i++) {
		           array[i] = scanner.nextInt();
		       }

		       //your code goes here
		          int sum=0;
		          for(int x=0;x<length;x++){
		              if(array[x]%4==0)
		              sum=sum+array[x];
		         }
		           System.out.println(sum);
		         }
		}
