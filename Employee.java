package exersice;

public class Employee {
    public int id;
    public String name;
    public double salary;

    public Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public void displayInfo(){
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
    public void increaseSalary(double percentage) {
        if (percentage <= 0) {
            System.out.println("Invalid percentage!");
            return;
        }
        salary += salary * percentage / 100;
        System.out.println("New Salary: " + salary);
    }
    public void getAnnualSalary(){
        System.out.println("Annual salary: " + salary * 12);
    }

    public static void main(String[] args){
        Employee employer = new Employee(101, "Ahmed", 10000);
        employer.displayInfo();
        System.out.println("----------------------------------");
        employer.increaseSalary(10);
        System.out.println("----------------------------------");
        employer.getAnnualSalary();
    }
}
