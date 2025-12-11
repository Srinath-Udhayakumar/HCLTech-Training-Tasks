package bean;
import dao.EmployeeDAO;
import java.util.*;

public class Employee {

    private static final Scanner scan = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        int id;
        String name;
        int salary;

        System.out.println("Employee Database");
        while(true){

            System.out.println("Press 1 to Add a New Employee");
            System.out.println("Press 2 to see an Employee Details");
            System.out.println("Press 3 to see All Employee Details");
            System.out.println("Press 4 to Update an Employee Details");
            System.out.println("Press 5 to Delete an Employee from Database");
            System.out.println("Press 6 to Exit the work");

            int enter  = scan.nextInt();

            if(enter==6) break;
            switch(enter){
                case 1:
                    System.out.println("Please enter the ID, NAME, SALARY");
                    id = scan.nextInt();
                    name = scan.next();
                    salary = scan.nextInt();
                    EmployeeDAO.addEmployee(id,name,salary);
                    break;
                case 2:
                    System.out.println("Please enter the Employee Name to see Details");
                    name = scan.next();
                    EmployeeDAO.fetchEmployeeByName(name);
                    break;
                case 3:
                    System.out.println("Fetching All Employee Details");
                    EmployeeDAO.fetchAllEmployees();
                    break;
                case 4:
                    System.out.println("Please Enter the Name of an Employee to Update Details");
                    name = scan.next();
                    salary = scan.nextInt();
                    EmployeeDAO.updateEmployeeDetails(name,salary);
                    break;
                case 5:
                    System.out.println("Please enter the Name of an Employee to Remove");
                    name = scan.next();
                    EmployeeDAO.deleteEmployeeByName(name);
                    break;
                default:
                    System.out.println("Please Enter a Valid Number from 1 to 6");
            }
        }

    }


}
