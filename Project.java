package exersice;

public class Project {
    private String projectName;
    private Employee projectManager;
    private Employee assignedEmployee1;
    private Employee assignedEmployee2;

    public Project(String projectName, Employee projectManager) {
        this.projectName = projectName;
        this.projectManager = projectManager;
    }

    public void assignEmployee(Employee employee) {

        if (assignedEmployee1 == null) {
            assignedEmployee1 = employee;
        }
        else if (assignedEmployee2 == null) {
            assignedEmployee2 = employee;
        }
        else {
            System.out.println("Project is full.");
        }
    }

    public void displayProjectInfo() {

        System.out.println("Project: " + projectName);
        System.out.println("----------------------------------");
        System.out.println("Project Manager:");
        System.out.println("ID: " + projectManager.id);
        System.out.println("Name: " + projectManager.name);
        System.out.println("Salary: " + projectManager.salary);
        System.out.println("----------------------------------");
        System.out.println("Employees:");

        if (assignedEmployee1 != null) {
            System.out.println("ID: " + assignedEmployee1.id);
            System.out.println("Name: " + assignedEmployee1.name);
            System.out.println("Salary: " + assignedEmployee1.salary);
        }
        System.out.println("----------------------------------");
        if (assignedEmployee2 != null) {
            System.out.println("ID: " + assignedEmployee2.id);
            System.out.println("Name: " + assignedEmployee2.name);
            System.out.println("Salary: " + assignedEmployee2.salary);
        }
    }

    public static void main(String[] args) {
        Employee mohamed = new Employee(100, "Mohamed", 15000);
        Employee ahmed = new Employee(101, "Ahmed", 10000);
        Employee ali = new Employee(102, "Ali", 9000);

        Project project = new Project("E-Commerce Automation Project", mohamed);
        project.assignEmployee(ahmed);
        project.assignEmployee(ali);

        project.displayProjectInfo();
    }
}