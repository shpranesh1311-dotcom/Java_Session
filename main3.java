class Student{
    String name;
    int age;
     Student(String n ,int a){
        name = n;
        age = a;
     }
    
    void display(){
        System.out.println("Student name: " + name);
        System.out.println("Student Age: " +age);

    }
}
class main3{
    public static void main(String[] args){
        Student s1 = new Student("WXYZ", 22);
        s1.display();
        Student s2 = new Student("ABC", 21);
        s2.display();
    }
}