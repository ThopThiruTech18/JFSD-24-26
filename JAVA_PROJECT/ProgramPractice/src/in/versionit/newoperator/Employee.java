package in.versionit.newoperator;

public class Employee {
	
	
	
	void printMessage(String name)
	{
		System.out.println("Welcome to VersionIT : "+name);
	}

	public static void main(String[] args)
	{
		Employee emp1=new Employee();  //ClassName name=new ClassName
		emp1.printMessage("Kiran");
	
	}
	
	
	

}
