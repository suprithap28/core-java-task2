//file:payroll/PayrollService.java

package payroll;
 
import hr.Employee;

class PayrollService{
	public static void main(String[]args){
		Employee em=new Employee();
		em.show();
		
		Manager mr=new Manager();
		mr.show();
	}
}
