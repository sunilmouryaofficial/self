package self;
//2. Write a Java program to create a class called "Dog" with a name and breed attribute.
//Create two instances of the "Dog" class, set their attributes using the constructor 
//and modify the attributes using the setter methods and print the updated values.

public class Dog {
	private String name ;
	private String breed;
	
	Dog(String name,String breed){
		this.name=name;
		this.breed=breed;
		
	}
	
	public String getName() {
		return  name;
	}
	public void  setName(String name) {
		this.name=name;
	}
	public String getBreed() {
		return breed;
		
	}
	public void setBreed(String breed) {
		this.breed=breed;
	}

	public static void main(String[] args) {
 
		Dog dog1=new Dog("Bravo","GreatDane");
		Dog dog2=new Dog("Blacky","Mix breed");
		
		System.out.println("Name: "+dog1.getName()+"\nBreed: "+ dog1.getBreed());
		System.out.println("Name: "+dog2.getName()+"\nBreed: "+ dog2.getBreed());
		
		System.out.println("After Updation");
		dog1.setBreed("Labrador Retriever");
		dog2.setName("Samy");
		
		System.out.println("Name: "+dog1.getName()+"\nBreed: "+ dog1.getBreed());
		System.out.println("Name: "+dog2.getName()+"\nBreed: "+ dog2.getBreed());
		

	}

}
