class Employee {

    private String name;
    private int salary;

    // Constructor
    Employee(String n, int s) {
        name = n;
        salary = s;
    }

    // Getter method
    String getName() {
        return name;
    }

    int getSalary() {
        return salary;
    }

    // Display method
    void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee Salary: " + getSalary());
    }
}

class encapsulation_eg3 {
    public static void main(String[] args) {

        Employee e1 = new Employee("Ram", 25000);

        e1.display();
    }
}