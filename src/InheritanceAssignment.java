//*************Assigment-1**************
class Employee {
    private int employeeId;
    private String employeeName;
    private double salary;

    public Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String toString() {
        return "Employee\nemployeeId: " + getEmployeeId() + "\nemployeeName: " + getEmployeeName() + "\nsalary: " + getSalary();
    }
}

class ContractEmployee extends Employee {
    private double wage;
    private float hoursWorked;

    public ContractEmployee(int empId, String name, double wage, float hoursWorked) {
        super(empId, name);
        this.wage = wage;
        this.hoursWorked = hoursWorked;
    }

    public void calculateSalary() {
        double salary = wage * hoursWorked;
        setSalary(Math.round(salary));
    }

    public double getWage() {
        return wage;
    }

    public void setWage(double wage) {
        this.wage = wage;
    }

    public float getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(float hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public String toString() {
        return "ContractEmployee\nemployeeId: " + getEmployeeId() +
                "\nemployeeName: " + getEmployeeName() +
                "\nsalary: " + getSalary() +
                "\nwage: " + getWage() +
                "\nhoursWorked: " + getHoursWorked();
    }
}

class PermanentEmployee extends Employee {
    private double basicPay;
    private double hra;
    private float experience;

    public PermanentEmployee(int empId, String name, double basicPay, double hra, float experience) {
        super(empId, name);
        this.basicPay = basicPay;
        this.hra = hra;
        this.experience = experience;
    }

    public void calculateMonthlySalary() {
        double variableComponent;

        if (experience < 3) {
            variableComponent = 0;
        } else if (experience < 5) {
            variableComponent = 0.05;
        } else if (experience < 10) {
            variableComponent = 0.07;
        } else {
            variableComponent = 0.12;
        }

        variableComponent = basicPay * variableComponent;
        double salary = basicPay + hra + variableComponent;
        setSalary(Math.round(salary));
    }

    public double getBasicPay() {
        return basicPay;
    }

    public void setBasicPay(double basicPay) {
        this.basicPay = basicPay;
    }

    public double getHra() {
        return hra;
    }

    public void setHra(double hra) {
        this.hra = hra;
    }

    public float getExperience() {
        return experience;
    }

    public void setExperience(float experience) {
        this.experience = experience;
    }

    public String toString() {
        return "PermanentEmployee\nemployeeId: " + getEmployeeId() +
                "\nemployeeName: " + getEmployeeName() +
                "\nsalary: " + getSalary() +
                "\nbasicPay: " + getBasicPay() +
                "\nhra: " + getHra() +
                "\nexperience: " + getExperience();
    }
}

//*******************inheritance_Assigment-1*******************

class Billd{

}

public class InheritanceAssignment {
    public static void main(String[] args) {
        PermanentEmployee permanentEmployee = new PermanentEmployee(711211, "Rafael", 1855, 115, 3.5f);
        permanentEmployee.calculateMonthlySalary();
        System.out.println("Hi " + permanentEmployee.getEmployeeName() + ", your salary is $" + permanentEmployee.getSalary());

        ContractEmployee contractEmployee = new ContractEmployee(102, "Jennifer", 16, 90);
        contractEmployee.calculateSalary();
        System.out.println("Hi " + contractEmployee.getEmployeeName() + ", your salary is $" + contractEmployee.getSalary());
    }
}
