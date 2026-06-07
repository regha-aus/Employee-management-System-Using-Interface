package EmployeeDetails;

public class Employee implements EmployeeOperation {
    private int empId;
    private String empName;
    private double basicSalary;

    public Employee(int empId,String empName,double basicSalary)
    {
        this.empId=empId;
        this.empName=empName;
        this.basicSalary=basicSalary;
    }
    public void addEmployee() {
        System.out.println("Employee Added Successfully");
    }

    @Override
    public void displayEmployee() {
        System.out.println("EmployeeId:"+empId);
        System.out.println("Employee Name:"+empName);

    }

    @Override
    public void calculateSalary() {
        double totalSalary=basicSalary+(basicSalary*0.20)+(basicSalary*0.10);
        System.out.println("Total Salary:"+totalSalary);

    }


}


