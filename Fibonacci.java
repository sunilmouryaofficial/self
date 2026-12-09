package self;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter cost of pen: ");
		int a = sc.nextInt();

		System.out.println("Enter no of pens purchased: ");
		int b = sc.nextInt();

		int totalCost = a * b;
		// double percentage=(b/a)*100;
		// System.out.println(percentage);
		System.out.println(totalCost);
		if (totalCost > 1000) {
			double discount = totalCost * 20 / 100;
			System.out.println("Discount: " + discount);
		} else {
			System.out.println("student is not eligible to sit in the exam");
		}

	}

}
