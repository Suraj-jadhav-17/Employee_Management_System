import java.util.Scanner;
import java.util.ArrayList;
public class EmployeeManagementSystem {
	static Scanner scan = new Scanner(System.in);
	public static Employee addEmployee(){
		System.out.println("Add new Employee......!!");
		System.out.println("Enter the id of Employee:");
		int id = scan.nextInt();
		
		scan.nextLine();

		System.out.println("Enter Employee Name:");
		String name = scan.nextLine();
		
		System.out.println("Enter Employee's salary:");
		double salary = scan.nextDouble();
		 
		 scan.nextLine();
		System.out.println("Enter designation of employee: ");
		String designation = scan.nextLine();
		
		Employee newEmployee = new Employee(id,name,salary,designation);
		System.out.println("Employee created ");
		return newEmployee;
	}
	public static int choiceMaker(){
		System.out.println("-------------------------------------------------------------");
		
				System.out.println("1= Add Employee");
				System.out.println("2= display Employees");
				System.out.println("3= update Employee");
				System.out.println("4= remove Employee");
				System.out.println("5= find Employee");
				System.out.println("0= Exit");
				System.out.println("..............................................................");
				System.out.println("Enter your Choice :");
				choiceNum= scan.nextInt();
				scan.nextLine();
				return choiceNum;
	}
	public static void main(String[] args){
		ArrayList<Employee> listOfEmployee = new ArrayList<Employee>();
		boolean toAddAnotherEmployee = true;
		
		
		System.out.println("==! Employee Management System !==");
		System.out.println("-------------------------------------------------------------");
		
		System.out.println("1= Add Employee");
		System.out.println("2= display Employees");
		System.out.println("3= update Employee");
		System.out.println("4= remove Employee");
		System.out.println("5= find Employee");
		System.out.println("0= Exit");
		System.out.println("..............................................................");
		
		
		while(choiceNum!=0){
			System.out.println("Enter Your Choice :");
		int choiceNum= scan.nextInt();
		scan.nextLine();
			switch(choiceNum){
			case 1:
			    while(toAddAnotherEmployee){
		    Employee createdEmployee =addEmployee();
			listOfEmployee.add(createdEmployee);
			System.out.println("!!--- Employee Added --!!");
			System.out.println("Enter 1 to add another employee or else enter 0");
			int toCheck = scan.nextInt();
			if(toCheck==1){
				toAddAnotherEmployee=true;
			}else{
				choiceNum =choiceMaker();
				toAddAnotherEmployee=false;
				continue;
			}
			  
		  
		}
			break;
			case 2:
			  for(Employee employee : listOfEmployee){
				  System.out.println("| "+employee.employeeId+"| "+employee.name+"| "+employee.salary+"| "+employee.designation);
			  }
			  choiceNum = choiceMaker();
			  continue;
			break;
		}
		}
		
		
		
		
		
	}
}
class Employee {
	
	int employeeId;
	String name;
	double salary;
	String designation;
	
	public Employee(int employeeId , String name , double salary , String designation){
		this.employeeId=employeeId;
		this.name=name;
		this.salary=salary;
		this.designation=designation;
	}
}