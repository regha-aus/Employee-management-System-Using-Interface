package EmployeeDetails;

public class EmployeeMain {
    public static void main(String[]args){

        Employee emp=new Employee(101,"Rahul", 30000);
        emp.addEmployee();
        emp.displayEmployee();
        emp.calculateSalary();
    }
}
