package dao;
import java.util.*;
import java.sql.*;

public class EmployeeDAO {

    public static final String url  = "jdbc:postgresql://localhost:5432/employee_db";
    public static final String user = "postgres";
    public static final String pass = "231429";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url,user,pass);
    }

    //CREATE
    public static void addEmployee(int id, String name, int salary) throws SQLException {
        String query = "insert into employee_details values(?,?,?)";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)){
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setInt(3,salary);
            ps.executeUpdate();
        }
    }

    //READ
    public static void fetchEmployeeByName(String name) throws SQLException {
        String query = "select * from employee_details where name = ?";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)){
            ps.setString(1,name);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    int id = rs.getInt("id");
                    String empName = rs.getString("name");
                    int salary = rs.getInt("salary");
                    System.out.println("[ID: "+id+"]   [Name: "+empName+"]   [Salary: "+salary+"]");
                }
            }
        }
    }

    public static void fetchAllEmployees() throws SQLException {
        String query = "select * from employee_details";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)){
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    int id = rs.getInt("id");
                    String empName = rs.getString("name");
                    int salary = rs.getInt("salary");
                    System.out.println("[ID: "+id+"]   [Name: "+empName+"]   [Salary: "+salary+"]");
                }
            }
        }
    }

    //UPDATE
    public static void updateEmployeeDetails(String name, int salary) throws SQLException {
        String query = "update employee_details set salary = ? where name = ?";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)){
            ps.setInt(1,salary);
            ps.setString(2,name);
            ps.executeUpdate();
            fetchAllEmployees();
        }
    }

    //DELETE
    public static void deleteEmployeeByName(String name) throws SQLException {
        String query = "delete from employee_details where name = ?";
        try(Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)){
            ps.setString(1,name);
            ps.executeUpdate();
            fetchAllEmployees();
        }
    }

}
