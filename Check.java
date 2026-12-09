package self;

import java.util.Scanner;

public class Check {

	public static void main(String[] args) {
 
//		Scanner sc =new Scanner(System.in);
//		char ch;
//		do {
//			System.out.println("Enter num1: ");
//		    int num1=sc.nextInt();
//		    
//		    System.out.println("Enter num2: ");
//		    int num2=sc.nextInt();
//		    
//		    int sum=num1+num2;
//		    System.out.println(sum);
//		    
//		    System.out.println("Do you wanna continue? ");
//		    ch=sc.next().charAt(0);
//		}while (ch=='y');
		int num=1;
		for (int i=0;i<=4;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print(num++);
			}
			System.out.println();
		}
		
}

}
