import java.util.Scanner;

class Employee {
    private int employeeNumber;
    private String employeeName;
    private double employeeSalary;

    public Employee(){

    }

    public Employee(int employeeNumber,String employeeName,double employeeSalary){
        this.employeeNumber = employeeNumber;
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
    }

    // setter================================

    public void setEmployeeNumber(int number){
        employeeNumber = number;
    }

    public void setEmployeeName(String name){
        employeeName = name;
    }

    public void setemployeeSalary(double salary){
        employeeSalary = salary;
    }

    // gatter===============================

    public int getEmployeeNumber(){
        return employeeNumber;
    }

    public String getEmployeeName(){
        return employeeName;
    }

    public double getEmployeeSalary(){
        return employeeSalary;
    }
}

public class EmployeeDemo{
    
    public static void main(String args []){

    Scanner sc = new Scanner(System.in);
    Employee emp = new Employee();

    System.out.print("Enter Employee Number");
    int employeeNumber = sc.nextInt();

    System.out.print("Enter Employee Name");
    String employeeName = sc.nextLine();

    System.out.print("Enter Employee Salary");
    double employeeSalary = sc.nextDouble();

    emp.setEmployeeName = employeeName;
    emp.setEmployeeNumber = employeeNumber;
    emp.setemployeeSalary = employeeSalary;

    System.out.println(emp.getEmployeeName());

    }
}
