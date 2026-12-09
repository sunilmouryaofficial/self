package self;
//6. Write a Java program to create a class called "Employee" with a name, job title, and salary attributes, 
//and methods to calculate and update salary.

public class Employee {

	private String name;
    private String jobtitle;
    private double salary;
    
    Employee(String name,String jobtitle,int salary){
    	this.name=name;
    	this.jobtitle=jobtitle;
    	this.salary=salary;
    }
    public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getJobtitle() {
		return jobtitle;
	}
	public void setJobtitle(String jobtitle) {
		this.jobtitle = jobtitle;
	}
	public double getSalary() {
    	return salary;
    }
    public void setSalary(int salary) {
    	this.salary=salary;
    	
    }
    
    public void  raiseSalary(double percentage) {
 		salary = (double)(salary + salary *  percentage / 100);
    }
    
    public void employeeDetails() {
      System.out.println("Name: "+name);
      System.out.println("Job title: "+jobtitle);
      System.out.println("Salary: "+salary);

    }
    public static void main(String[]args) {
    	
    	Employee obj=new Employee("Sunil","Fresher",10000);
    	Employee obj1=new Employee("Anil","Accounts",40000);


    	obj.employeeDetails();
    	obj1.employeeDetails();
    	obj.raiseSalary(15);
    	obj1.raiseSalary(20);
    	System.out.println("Salary after raise");
    	obj.employeeDetails();
    	obj1.employeeDetails();
    	

    }
    
}
