package Java;

public class EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {2,11,5,6,7,4};
		int e=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				e=e+1;
			}
		}
		System.out.println("The no.of even numbers are:"+e);
		System.out.println("The even numbers are:");
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.print(arr[i]+"  ");
			}			
		}
		System.out.println("The no.of even numbers are:"+(arr.length-e));
		System.out.println("The odd numbers are:");
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2!=0) {
				System.out.print(arr[i]+"  ");
			}			
		}
		
		

	}

}
