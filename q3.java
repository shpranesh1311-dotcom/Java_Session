class Employee{
    void calculatebonus(double salary){
        System.out.println("Bonus 10%");
        double bonus = salary * (0.10);
        double total = salary +  bonus;
        System.out.println("Final Salary: " +total);
    }
}

class Manager extends Employee{
    @Override
     void calculatebonus(double salary){
        System.out.println("Bonus 15%");
        double bonus = salary * (0.15);
        double total = salary +  bonus;
        System.out.println("Bonus: " +bonus);
        System.out.println("Final Salary: " +total);
    }
}

class q3{
    public static void main(String[] args){
        Manager m = new Manager();
        m.calculatebonus(12000.00);
    }
}