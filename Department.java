package exersice;

public class Department {
    private String departmentName;
    private Employee manager;
    private Employee employee1;
    private Employee employee2;
    public Department(String departmentName, Employee manager) {
        this.departmentName = departmentName;
        this.manager = manager;
    }
    public void addEmployee(Employee employee) {
        if (employee1 == null) {
            employee1 = employee;
        }
        else if (employee2 == null) {
            employee2 = employee;
        } else {
            System.out.println("Department is full.");
        }
    }
    public void displayDepartmentInfo() {
        System.out.println("Department: " + departmentName);
        System.out.println("----------------------------------");
        System.out.println("Manager:");
        System.out.println("ID: " + manager.id);
        System.out.println("Name: " + manager.name);
        System.out.println("Salary: " + manager.salary);
        System.out.println("----------------------------------");
        System.out.println("Employees:");
        if (employee1 != null) {
            System.out.println("ID: " + employee1.id);
            System.out.println("Name: " + employee1.name);
            System.out.println("Salary: " + employee1.salary);
        }
        System.out.println("----------------------------------");
        if (employee2 != null) {
            System.out.println("ID: " + employee2.id);
            System.out.println("Name: " + employee2.name);
            System.out.println("Salary: " + employee2.salary);
        }
    }
    public double getTotalSalary() {
        double total = manager.salary;
        if (employee1 != null) {
            total += employee1.salary;
        }
        if (employee2 != null) {
            total += employee2.salary;
        }
        return total;
    }
    public static void main(String[] args) {
        Employee manager = new Employee(100, "Salem", 15000);
        Department department = new Department("Software Testing", manager);
        department.addEmployee(new Employee(101, "Ahmed", 10000));
        department.addEmployee(new Employee(102, "Ali", 9000));

        department.displayDepartmentInfo();
        System.out.println("----------------------------------");
        department.getTotalSalary();
    }
}
