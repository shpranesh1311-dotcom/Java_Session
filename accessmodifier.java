class Employee{
    private int salary = 30000;
    int age = 20;
    protected String dept = "It";
    public String name = "xyz";
    public void displayDetails(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);
    }
}
class accessmodifier{
    public static void main(String[] args){
        Employee e1 = new Employee();
        e1.displayDetails();
        System.out.println("Name:" + e1.name);
        System.out.println("Age:" + e1.age);
        System.out.println("Department:" + e1.dept);  
    }
}