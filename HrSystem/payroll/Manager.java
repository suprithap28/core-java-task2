//file:payroll/Manager.java

package payroll;

import hr.Employee;

public class Manager extends Employee {
    public void displayInfo() {
		Manager mr=new Manager();
		mr.show();
		mr.name="iyan";
		mr.salary=5000;
		mr.show();
		 
		Employee em=new Employee();
		em.show();
    }
}
