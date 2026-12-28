import java.util.Scanner;
class Employee{
    protected String name;
    protected double basesalary;
    
    Employee(String n, double s){
        name = n;
        basesalary = s;
    }
    public double calculateSalary(){
        return basicsalary;
    }
}
class Manager extends Employee{
    Manager(String n, double s ){
        super(n,s);
    }
    @Override
    public double calculateSalary(){
        return basicsalary * 1.20;
    }
}
class Intern extends Employee {

    Intern(String n, double s) {
        super(n,s);
    }
    @Override
    public double calculateSalary() {
        return baseSalary * 0.50;
    }
}