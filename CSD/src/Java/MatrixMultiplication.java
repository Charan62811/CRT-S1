package Java;
import java.util.Scanner;
public class MatrixMultiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int i,j,k,r,c;
		System.out.print("Enter the rows:");
		r=s.nextInt();
		System.out.print("Enter the columns:");
        c=s.nextInt();
        int [][] a=new int[r][c];
        int [][] b=new int[r][c];
        int [][] result=new int[r][c];
        for(i=0;i<r;i++) {
        	for(j=0;j<c;j++) {
        		System.out.println("Enter the["+i+"]"+j+"a matrix :");
        		a[i][j]=s.nextInt();
        	}
        }
        for(i=0;i<r;i++) {
        	for(j=0;j<c;j++) {
        		System.out.println("Enter the["+i+"]"+j+"b matrix :");
        		b[i][j]=s.nextInt();
        	}
        }
        for(i=0;i<r;i++) {
        	for(j=0;j<c;j++) {
        		for(k=0;k<c;k++) {
        		result[i][j]+=a[i][k]*b[k][j];
        		}
        		System.out.print(result[i][j]+" ");
        	}
        	System.out.println();
        }
        
	}

}
