package Java;
import java.util.Scanner;
public class Recursion {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		Scanner s=new Scanner(System.in);
		System.out.print("Enter how many numbers want to add:");
		int n=s.nextInt();
		int res=sum(n);
		System.out.println("Sum of first " +n+ " is:"+res);
	}
		 static int sum(int num) {
			if(num>0) {
				return num+sum(num-1);
			}
			else {
				return 0;
			}
		}


	

}
