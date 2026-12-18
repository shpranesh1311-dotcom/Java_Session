class Student{
    String name;
    int rollno;
    int mark;

    void display(){
        System.out.println(name);
        System.out.println(rollno);
        System.out.println(mark);

    }

    public static void main(String[] args){
        Student s1 = new Student();
        s1.name = "Ram";
        s1.rollno = 30;
        s1.mark = 80;
        s1.display();
    }

}