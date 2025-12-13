package test;
import bean.Employee;
import dao.EmployeeDAO;
import org.junit.jupiter.api.*;

import java.sql.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeTest {

    private static Connection conn;
    private EmployeeDAO dao;

    @BeforeAll
    static void setupDatabase() throws Exception {
        // In-memory H2 DB  (JUnit Testing)
        conn = DriverManager.getConnection("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1");

        // Create test table
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE employee_details (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "salary INT NOT NULL)");
        }
    }

    @AfterAll
    static void tearDownDatabase() throws Exception {
        if (conn != null && !conn.isClosed()) conn.close();
    }

    @BeforeEach
    void setupDAO() {
        dao = new EmployeeDAO();
    }

    @AfterEach
    void clearTable() throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute("TRUNCATE TABLE employee_details");
        }
    }

    @Test
    void testInsertAndGetById() throws Exception {
        Employee addEmp = new Employee(1, "Alice", 30000);
        //CREATE METHOD
        dao.addEmployee(conn, addEmp);
        //READ METHOD
        Employee fetched = dao.fetchEmployeeById(conn, addEmp.getId());

        assertNotNull(fetched);   //Checking Not Null
        assertEquals(addEmp, fetched);  //Checking Equals
    }

    @Test
    void testGetAll() throws Exception {
        dao.addEmployee(conn, new Employee(1, "Alice", 30000));
        dao.addEmployee(conn, new Employee(2, "Bob", 40000));

        List<Employee> list = dao.fetchAllEmployees(conn);

        assertEquals(2, list.size());
    }

    @Test
    void testUpdate() throws Exception {
        dao.addEmployee(conn, new Employee(1, "Alice", 30000));

        Employee updated = new Employee(1, "Alice", 35000);
        int rows = dao.updateEmpDetailsById(conn, updated);
        assertEquals(1, rows);

        Employee afterUpdate = dao.fetchEmployeeById(conn, updated.getId());
        assertNotNull(afterUpdate);
        assertEquals(35000, afterUpdate.getSalary());
    }

    @Test
    void testDelete() throws Exception {
        Employee emp = new Employee(1, "Alice", 30000);
        dao.addEmployee(conn, emp);

        int rows = dao.deleteEmployeeById(conn, emp.getId());
        assertEquals(1, rows);

        Employee deleted = dao.fetchEmployeeById(conn, emp.getId());
        assertNull(deleted);   // Checking Null for Deleted Row
    }
}
