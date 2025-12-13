package dao;
import bean.Employee;

import java.util.*;
import java.sql.*;

public class EmployeeDAO {

    public EmployeeDAO(){}

    public static final String url  = "jdbc:postgresql://localhost:5432/employee_db";
    public static final String user = "postgres";
    public static final String pass = "231429";


    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url,user,pass);
    }

    //CREATE
    public void addEmployee(Connection conn, Employee e) throws SQLException {
        final String query = "insert into employee_details (id, name, salary) values(?,?,?)";
        try(PreparedStatement ps = conn.prepareStatement(query)){
            ps.setInt(1,e.getId());
            ps.setString(2,e.getName());
            ps.setInt(3,e.getSalary());
            ps.executeUpdate();
        }
    }

    //READ
    public Employee fetchEmployeeById(Connection conn, int id) throws SQLException {
        final String query = "select * from employee_details where id = ?";
        try(PreparedStatement ps = conn.prepareStatement(query)){
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return new Employee(rs.getInt("id"),rs.getString("name"),rs.getInt("salary"));
                }else return null;
            }
        }
    }

    public List<Employee> fetchAllEmployees(Connection conn) throws SQLException {
        final String query = "select * from employee_details order by id";
        List<Employee> employeeList = new ArrayList<>();
        try(PreparedStatement ps = conn.prepareStatement(query)){
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    int id = rs.getInt("id");
                    String empName = rs.getString("name");
                    int salary = rs.getInt("salary");
                    employeeList.add(new Employee(id,empName,salary));
                }
            }
        }
        return employeeList;
    }

    //UPDATE
    public int updateEmpDetailsById(Connection conn, Employee e) throws SQLException {
        final String query = "update employee_details set salary = ? where id = ?";
        try(PreparedStatement ps = conn.prepareStatement(query)){
            ps.setInt(1,e.getSalary());
            ps.setInt(2,e.getId());
            return ps.executeUpdate();
        }
    }

    //DELETE
    public int deleteEmployeeById(Connection conn, int id) throws SQLException {
        String query = "delete from employee_details where id = ?";
        try(PreparedStatement ps = conn.prepareStatement(query)){
            ps.setInt(1,id);
            return ps.executeUpdate();
        }
    }

}
