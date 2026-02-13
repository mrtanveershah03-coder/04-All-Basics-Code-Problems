import java.util.*;
public class EmployeeTestELC{
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);

        String firstName = sc.next();
        String lastName = sc.next();
        int employeeId = sc.nextInt();	
        double salary = sc.nextDouble();	
        int NoOfProject = sc.nextInt();

        Employee emp = new Employee(firstName,lastName,employeeId,salary,NoOfProject);
        emp.calculateSalary();
        System.out.println(emp);
        

    }
}


class Employee {
    
    private String firstName;
    private String lastName;
    private int employeeId ;	
    private double salary ;	
    private int NoOfProject;

    public Employee(){

    }

    public Employee(String firstName,String lastName,int employeeId,double salary,int NoOfProject){

        this.firstName = firstName;
        this.lastName = lastName;
        this.employeeId = employeeId;
        this.salary = salary;
        this.NoOfProject = NoOfProject;
    }

    public void calculateSalary(){
        if(NoOfProject<0){
            System.out.println("Number of projects cannot be negative");
            System.exit(0);
        }
        else if(NoOfProject<10 && NoOfProject>0){
            salary = salary + 5000;
        }
        else if (NoOfProject>=10 && NoOfProject<20){
            salary = salary + 10000;
        }
        else if(NoOfProject>=20){
            salary = salary + 15000;
        }
    }
    
    public String toString() {
    return "Employee [firstName=" + firstName +
           ", lastName=" + lastName +
           ", employeeId=" + employeeId +
           ", salary=" + salary +
           ", noOfProject=" + NoOfProject + "]";
}

    
}