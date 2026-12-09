package self;
//1. Write a Java program to create a class called "Person" with a name and age attribute. 
//Create two instances of the "Person" class, set their attributes using the constructor, and print their name and age.


public class Person {

	private int age;
	private String name;
	
	Person(String name,int age ){
		this.name=name;
		this.age=age;
		
		System.out.println("Name: "+name+ "\nAge: "+age);
		
	}
	
	public static void main(String[]args) {
		
		Person obj=new Person("Sunil",22);
		
	}
}
