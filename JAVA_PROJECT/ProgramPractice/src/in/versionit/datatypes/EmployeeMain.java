package in.versionit.datatypes;

public class EmployeeMain {
	
	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.printWelcomeMessage();
		System.out.println(emp.getClass().getName());
	}

}
