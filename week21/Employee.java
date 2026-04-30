package week21;

import java.util.ArrayList;

public class Employee {
    private String name ;
    private double salary;
    private String type;
    private ArrayList<String> benefits;
    private String department;

    //constructor
    public  Employee(String name, double salary, String type,ArrayList<String> benefits, String department) {
        this.name = name;
        this.salary = salary;
        this.type = type;
        this.benefits = benefits;
        this.department = department;
    }
    //getter
    public  String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public  String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public  ArrayList<String> getBenefits() {
        return benefits;
    }
    public  void setBenefits(ArrayList<String> benefits) {
        this.benefits = benefits;
    }
    public   String getName() {
        return  name;
    }
    public   void setName(String name) {
        this.name = name ;

    }
    public   double getSalary() {
        return salary;
    }
    public   void setSalary(double salary) {
        this.salary = salary;
    }
    public String toString() {
        return "==================================\n"
                +"Employee \nname="
                + name +"\nsalary="
                + salary + "\ntype="
                + type + "\nbenefits="
                + benefits + "\ndepartment="
                + department
                +"\n==================================";
    }

}
