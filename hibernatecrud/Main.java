package hibernatecrud;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // CREATE
        Employee e1 = new Employee("Abhijeet", 50000);
        dao.saveEmployee(e1);

        // READ
        List<Employee> list = dao.getEmployees();
        for (Employee e : list) {
            System.out.println(e.getId() + " " + e.getName() + " " + e.getSalary());
        }

        // UPDATE
        dao.updateEmployee(1, "Updated Name");

        // DELETE
        dao.deleteEmployee(1);
    }
}