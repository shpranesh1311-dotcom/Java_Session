class Employee {
    int emp_id = 10;
    String name = "ABCS";
    int salary = 12000;

    

    void display() {
        System.out.println(emp_id);
        System.out.println(name);
        System.out.println(salary);
    }
}

class Developer extends Employee {
    void displayrole(){
        System.out.println("Python developer");
    }


}

class inheritance2 {
    public static void main(String[] args) {
        Developer d = new Developer();
        d.display();
        d.displayrole();
    }
    
}