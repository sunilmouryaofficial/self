package self;
//4. Write a Java program to create a class called "Circle" with a radius attribute. 
//You can access and modify this attribute. Calculate the area and circumference of the circle.

public class Circle {
	private int radius;
	private double pie=3.14;
	
	Circle(int radius ){
		this.radius=radius;
	}
	
	public int getRadius() {
		return radius;
	}
	
	public void setRadius(int radius) {
		this.radius = radius;
	}



	public double area() {
		return (pie*(radius*radius));
	}
	public double circumference() {
		return (2*pie*radius);
	}
	
	public static void main(String[]args) {
		Circle obj=new Circle(3);
		
 		System.out.println(obj.area());
		System.out.println(obj.circumference());
		
		obj.setRadius(4);
		System.out.println("After modification ");
		
		System.out.println(obj.area());
		System.out.println(obj.circumference());
		
	}

	
}
