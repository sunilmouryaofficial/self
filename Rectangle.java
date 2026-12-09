package self;
import java.util.*;

//3. Write a Java program to create a class called "Rectangle" with width and height attributes.
//Calculate the area and perimeter of the rectangle.

public class Rectangle {
	private int l;
	private int b;
    Rectangle(int l,int b){
		this.l=l;
		this.b=b;
	}
	public int area(){
		return l*b;
	}
	public int perimeter() {
		return 2*(l+b);
	}
	
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter length of the rectangle: ");
		int l=sc.nextInt();
		System.out.println("Enter the breadth of the rectangle: ");
		int b=sc.nextInt();
		
		Rectangle obj=new Rectangle(l,b);
		obj.area();
		obj.perimeter();
		System.out.println(obj.area()+"\n"+obj.perimeter());
	}
}
