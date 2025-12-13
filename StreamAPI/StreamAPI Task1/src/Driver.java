import exceptions.EmployeeNotFoundException;
import pojo.EmployeeDetails;

import java.util.*;

public class Driver {
    public static void main(String[] args) {
        List<EmployeeDetails> employeeDetailsList = new ArrayList<>();
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter the number of employees to be added");
        int n = Integer.parseInt(scan.next());
        for (int i = 0; i < n; i++) {
            System.out.println("Please Enter Employee ID");
            int id = Integer.parseInt(scan.next());
            scan.nextLine();
            System.out.println("Please enter Employee Name");
            String name = scan.nextLine();

            employeeDetailsList.add(new EmployeeDetails(id,name));
        }

        System.out.println("Press 1 to search a particular Employee");
        System.out.println("Press 2 to Filter and display the employees whose name starts with 'Any Letter' ");
        int enter = scan.nextInt();
        scan.nextLine();
        if(enter==1){
            System.out.println("Please enter the employee name to search");
            String searchName = scan.nextLine();
            boolean isPresent = employeeDetailsList.stream().anyMatch( a -> a.getName().equalsIgnoreCase(searchName));
            try{
                if(isPresent) System.out.println(searchName+" is present");
                else throw new EmployeeNotFoundException(searchName+" is not present");
            } catch (EmployeeNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }else if(enter==2){
            System.out.println("Please enter the starting letter");
            String letter = scan.next();
            List<EmployeeDetails> res = employeeDetailsList.stream().filter(s ->s.getName().startsWith(letter)).toList();
            if(res.isEmpty()) System.out.println("No Employees with that starting letter");
            else res.forEach(System.out::println);
        }else System.out.println("Enter either 1 or 2");
        scan.close();
    }
}
