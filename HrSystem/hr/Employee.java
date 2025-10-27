//file:hr/Employee.java

package hr;

public class Employee {
    protected String name="ian";
    protected double salary=5000;
	 
	 protected void show(){
		System.out.println("Manager Name: " + name);       // Accessible
        System.out.println("Manager Salary: " + salary); 
}
