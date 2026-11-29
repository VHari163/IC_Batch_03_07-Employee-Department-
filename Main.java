
public class Main {
    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        dao.getAllEmployees();

        dao.displayAllEmployees();

        System.out.println("\n========== SEARCH EMPLOYEE ==========");

        Employee e = dao.searchEmployee(101);

        if (e != null) {
            e.displayEmployee();
        } else {
            System.out.println("Employee not found");
        }

        System.out.println("\n========== CHECK EMPLOYEE ID ==========");

        if (dao.checkEmployee(102)) {
            System.out.println("Employee ID exists");
        } else {
            System.out.println("Employee ID does not exist");
        }

        System.out.println("\n========== INSERT EMPLOYEE ==========");

        Employee e6 = new Employee(106, "Arun", "Development", 55000);
        dao.insertEmployee(e6);

        System.out.println("\n========== UPDATE SALARY ==========");

        dao.updateSalary(102, 48000);

        System.out.println("\n========== DISPLAY BY DEPARTMENT ==========");

        dao.displayByDepartment("Development");

        System.out.println("\n========== REMOVE EMPLOYEE ==========");

        dao.removeEmployee(104);

        System.out.println("\n========== FINAL EMPLOYEE DETAILS ==========");

        dao.displayAllEmployees();

        System.out.println("Total Employees in HashMap: " + dao.getEmployeeCount());
    }
}
