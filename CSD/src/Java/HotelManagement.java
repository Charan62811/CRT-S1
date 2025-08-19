package Java;
import java.util.Scanner;
public class HotelManagement {
	public static void main(String[] args) {
		float CBP=250.00f,CLP=300f,FFP=280.00f,CCP=230.00f,PP=50.00f,PCP=200.00f,MCP=245.00f,BSP=100.00f;
		float total_bill=0,disc,final_bill;
		System.out.println("----------WELCOME------------");
		System.out.println("************MENU**************");
		System.out.println("1.Chicken Biryani-250Rs");
		System.out.println("2.Chicken Lollipop-300Rs");
		System.out.println("3.Fish Fry-280Rs");
		System.out.println("4.Chilli Chicken-230Rs");
		System.out.println("5.Parota-2Pcs-50Rs");
		System.out.println("6.Panner curry-200Rs");
		System.out.println("7.Mushroom Curry-245Rs");
		System.out.println("8.ButterScotch-100Rs");
		System.out.println("If your bill is morethan 1000 then 10 % discount is available!!!!!!!!!");
		Scanner sc=new Scanner(System.in);
		while(true) {
			System.out.println("Enter item number:");
			int item=sc.nextInt();
			System.out.println("Enter quantity please:");
			int quan=sc.nextInt();
			switch(item) {
			case 1:
				total_bill+=CBP*quan;
				break;
			case 2:
				total_bill+=CLP*quan;
				break;
			case 3:
				total_bill+=FFP*quan;
				break;
			case 4:
				total_bill+=CCP*quan;
				break;
			case 5:
				total_bill+=PP*quan;
				break;
			case 6:
				total_bill+=PCP*quan;
				break;	
			case 7:
				total_bill+=MCP*quan;
				break;	
			case 8:
				total_bill+=BSP*quan;
				break;	
			default:
				System.out.println("Invalid choice!!Try again");
				continue;
			
			}
			System.out.println("Wanna eat more items(Yes) or can i prepare bill(No):");
			char finaldec=sc.next().charAt(0);
			if(finaldec=='n'||finaldec=='N') {
				break;
			}
		}
		System.out.println("Total Bill is:"+total_bill);
		
		System.out.println("THANK YOU!!!");
		if(total_bill>1000) {
			System.out.println("Hurry!! U got 10% discounttt");
			disc=total_bill*0.1f;
			final_bill=total_bill-disc;
			System.out.println("Final Bill:"+final_bill);
		}
		else {
			System.out.println("No discount Applied");
			System.out.println("Final Bill:"+total_bill);
		}
			
		}
		
		

}

