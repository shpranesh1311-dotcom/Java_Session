class Employee {

    private String name;
    private int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;

        System.out.println("Name: " + this.name);
        System.out.println("Salary: " + this.salary);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Ram", 25000);
        Employee e2 = new Employee("Sam", 30000);
    }
}