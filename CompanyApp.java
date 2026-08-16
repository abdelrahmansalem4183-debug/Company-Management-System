package exersice;

public class CompanyApp {

    public static void main(String[] args) {
        Employee manager = new Employee(100, "Mohamed", 15000);
        Employee ahmed = new Employee(101, "Ahmed", 10000);
        Employee ali = new Employee(102, "Ali", 9000);

        Department department = new Department("Software Testing", manager);
        department.addEmployee(ahmed);
        department.addEmployee(ali);
        department.displayDepartmentInfo();
        System.out.println("----------------------------------");
        ahmed.increaseSalary(10);
        department.displayDepartmentInfo();

        System.out.println("----------------------------------");
        System.out.println("Total Salary: " + department.getTotalSalary());
    }
}