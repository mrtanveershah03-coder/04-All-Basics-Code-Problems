import java.util.*;
public class EmployeeSystem{
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        if(choice==3){
            System.out.println("Invalid Choice");
        }
        else{
            int id = sc.nextInt();
            String name = sc.next();
            double salary = sc.nextDouble();
            PermanentEmployee Pemp = new PermanentEmployee(salary,id,name);
            System.out.println(Pemp);
            Pemp.netsalary();
            
        }
        
    }
}

class Employee {
    protected int employeeId;
    protected String employeeName;
    protected double employeeSalary;

    public Employee(int employeeId,String employeeName,double employeeSalary){
        if(employeeId<=0){
            System.out.println("Invalid Employee Id");
            System.exit(0);
        }
        else if(employeeSalary<=0){
            System.out.println("Salary can't be 0 or negative");
            System.exit(0);
            
        }
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
    }
}

class PermanentEmployee extends Employee{
    protected double providentfund;

    public PermanentEmployee(double providentfund,int employeeId,String employeeName,double employeeSalary){
        super(employeeSalary,employeeId,employeeName);
        this.providentfund = (employeeSalary*12)/100;
        
    }

    public String toString(){
        return "PermanentEmployee [empoyeeId="+employeeId+", employeeName="+employeeName+", employeeSalary="+employeeSalary+", providentfund="+providentfund+"]";
    }

    public void netsalary(){
        double netSalary = this.providentfund + salary;
        System.out.println("Net Salary is :"+ netSalary);
    }

    

}