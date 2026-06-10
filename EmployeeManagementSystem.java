import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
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
	public static Employee updateEmployee(Employee employee){
		if(employee==null){
			System.out.println("Id not found .....!!!");
			return null;
		}
		System.out.println("| "+employee.employeeId+"| "+employee.name+"| "+employee.salary+"| "+employee.designation+"||");
		System.out.println("1= update Name" );
		System.out.println("2= update salary");
		System.out.println("3= update designation");
		System.out.println("------------------------------------------------------------------------");
		System.out.println("Enter your choice :");
		int updateChoice= scan.nextInt();
		scan.nextLine();
		switch(updateChoice){
			case 1:
			System.out.println("Enter name to update:");
			String updatedName=scan.nextLine();
			if(updatedName!=null|| !updatedName.isBlank()){
				employee.name=updatedName;
			}
			
			System.out.println("name Updated......");
			break;
			case 2:
			System.out.println("Enter salary to update :");
			double updatedSalary = scan.nextDouble();
			scan.nextLine();
				if(updatedSalary>=0){
					employee.salary= updatedSalary;
					System.out.println("salary Updated......");
				}else
					System.out.println("Invalid Salary Input");
			break;
			case 3:
			System.out.println("Enter designation to update:");
			String updatedDesignation=scan.nextLine();
				if(updatedDesignation!=null|| !updatedDesignation.isBlank()){
					employee.designation=updatedDesignation;
					System.out.println("designation Updated......");
				}else
					System.out.println("Invalid designation Input");
			break;
			default:
			  System.out.println("Invalid Choice Input");
		} 	
		System.out.println("| "+employee.employeeId+"| "+employee.name+"| "+employee.salary+"| "+employee.designation+"||");
		return employee;
	}
	public static boolean removeEmployee(Employee employee,List<Employee> employees){
		if(employee==null && employees==null){
			System.out.println("Invalid input or Internal error occured");
			return false;
		}
		if(employees.isEmpty()){
			System.out.println("No Employee Added yet ........");
			return false;
		}
		employees.remove(employee);
		System.out.println("Employee removed .....");
		for(Employee emp : employees){
				  System.out.println("| "+emp.employeeId+"| "+emp.name+"| "+emp.salary+"| "+emp.designation);
			  }
		return true;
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
				int choiceNum= scan.nextInt();
				scan.nextLine();
				return choiceNum;
	}
	public static void main(String[] args){
		ArrayList<Employee> listOfEmployee = new ArrayList<Employee>();
		boolean toAddAnotherEmployee = true;
		
		
		boolean isLogin = true;
		
		while(isLogin){
			
		int choiceNum= choiceMaker();
		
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
			}else
				toAddAnotherEmployee=false;
		}
			break;
			case 2:
			  for(Employee employee : listOfEmployee){
				  System.out.println("| "+employee.employeeId+"| "+employee.name+"| "+employee.salary+"| "+employee.designation);
			  }
			  
			break;
			case 3:
			Employee toUpdate= null;
			System.out.println("Enter id of Employee to update employee :");
			int toUpdateId = scan.nextInt();
			scan.nextLine();
			
			for(Employee employee:listOfEmployee){
				if(employee.employeeId== toUpdateId){
					toUpdate=employee;
					break;
				}
			}
			
			updateEmployee(toUpdate);
			break;
			case 4:
			    for(Employee employee : listOfEmployee){
				  System.out.println("| "+employee.employeeId+"| "+employee.name+"| "+employee.salary+"| "+employee.designation);
			  }
			  System.out.println("-------------------------------------------------------------");
			  System.out.println("Enter id of employee to remove :");
			  int toRemoveId= scan.nextInt();
			  scan.nextLine();
			  Employee toRemoveEmployee = null;
			  for(Employee emp:listOfEmployee){
				if(emp.employeeId== toRemoveId){
					toRemoveEmployee=emp;
					break;
				}
				
			}
			removeEmployee(toRemoveEmployee,listOfEmployee);
			break;
			case 5:
				System.out.println("Enter id to find Employee:");
				int idToFind = scan.nextInt();
				scan.nextLine();
				Employee fetchedEmployee = null;
				for(Employee emp:listOfEmployee){
					if(emp.employeeId==idToFind){
						fetchedEmployee=emp;
						System.out.println("| "+emp.employeeId+"| "+emp.name+"| "+emp.salary+"| "+emp.designation);
						
						System.out.println("Employee found..............................................");
						break;
					}
				}
				if(fetchedEmployee==null){
					System.out.println("Employee not found ....!!!!!!");
				}
				
			break;
			case 0:
			System.out.println("Logged out.........................");
			isLogin=false;
			break;
			default:
			System.out.println("Invalid choice ....try again....!!!");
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