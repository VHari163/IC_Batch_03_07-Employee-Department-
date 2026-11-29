
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class EmployeeDAO {

    private HashMap<Integer, Employee> employees = new HashMap<>();

    public HashMap<Integer, Employee> getAllEmployees() {
        employees.clear();

        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                employees.put(e.getEmployeeId(), e);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return employees;
    }

    public void displayAllEmployees() {
        System.out.println("\n========== ALL EMPLOYEES ==========");

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            System.out.println("Key: " + entry.getKey());
            entry.getValue().displayEmployee();
        }
    }

    public Employee searchEmployee(int employeeId) {
        return employees.get(employeeId);
    }

    public boolean checkEmployee(int employeeId) {
        return employees.containsKey(employeeId);
    }

    public void updateSalary(int employeeId, double salary) {
        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                Employee e = employees.get(employeeId);

                if (e != null) {
                    e.setSalary(salary);
                }

                System.out.println("Salary updated successfully");
            } else {
                System.out.println("Employee not found in database");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void removeEmployee(int employeeId) {
        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                employees.remove(employeeId);
                System.out.println("Employee removed successfully");
            } else {
                System.out.println("Employee not found in database");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayByDepartment(String department) {
        System.out.println("\n========== " + department + " EMPLOYEES ==========");

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            Employee e = entry.getValue();

            if (e.getDepartment().equalsIgnoreCase(department)) {
                e.displayEmployee();
            }
        }
    }

    public int getEmployeeCount() {
        return employees.size();
    }


public void insertEmployee(Employee e) {
    String sql = "INSERT INTO employees VALUES (?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setString(3, e.getDepartment());
        ps.setDouble(4, e.getSalary());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            employees.put(e.getEmployeeId(), e);
            System.out.println("Employee inserted successfully");
        }

    } catch (Exception ex) {
        System.out.println(ex.getMessage());
    }
}

}
