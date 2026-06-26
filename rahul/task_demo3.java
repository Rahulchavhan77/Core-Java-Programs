package com.rahul;

class employee {
    int employeeID;
    String employeeName;
    double salary;

    public int getemployeeID() {
        return employeeID;
    }

    public void setemployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public String getemployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }
}

public class task_demo3 {
    public static void main(String[] args) {
        employee obj = new employee();

        obj.setemployeeID(786);
        obj.setEmployeeName("RAHUL");
        obj.setSalary(111000);

        System.out.println(obj.getemployeeID());
        System.out.println(obj.getemployeeName());
        System.out.println(obj.getSalary());
    }
}