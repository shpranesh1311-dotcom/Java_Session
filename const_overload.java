class Student {
    String name;
    int age;  
    String dept;

    Student() {
        name = "Pranesh";
        age = 20;
    }
     
    Student(String n) {
        name = n;
        age = 19;
        dept = "CS";
    }

    Student(String n, int a){
        name = n;
        age = a;
        dept = "AI&DS";
    }

    Student(String n, int a, String d){
        name = n;
        age = a;
        dept = d;
    }



    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department:" +dept);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("ABC");
        Student s3 = new Student("XYZ",20);
        Student s4 = new Student("PQR",30,"ECE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
        
    }
}