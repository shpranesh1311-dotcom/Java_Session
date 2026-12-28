import java.util.Scanner;

class Shape {
    double area;

    void calculateArea() {
        System.out.println("Area of Shape");
    }
}

class Circle extends Shape {

    double radius;

    Circle(double r) {
        radius = r;
    }

    @Override
    void calculateArea() {
        area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
    }
}

class Rectangle extends Shape {

    double length, breadth;

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    @Override
    void calculateArea() {
        area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
}

class Triangle extends Shape {

    double base, height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }

    @Override
    void calculateArea() {
        area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
    }
}

class shape_calculation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Shape s;

        double largestarea = 0;
        String largestshape = "";

        // Circle
        System.out.print("Enter Circle Radius: ");
        double r = sc.nextDouble();

       

        // Rectangle
        System.out.print("\nEnter Rectangle Length: ");
        double l = sc.nextDouble();

        System.out.print("Enter Rectangle Breadth: ");
        double b = sc.nextDouble();

        

        // Triangle
        System.out.print("\nEnter Triangle Base: ");
        double base = sc.nextDouble();

        System.out.print("Enter Triangle Height: ");
        double h = sc.nextDouble();

        sc.nextLine();

        s = new Circle(r);
        s.calculateArea();

        if(s.area>largestarea){
            largestarea = s.area;
            largestshape = "circle";
        }

        s = new Rectangle(l, b);
        s.calculateArea();

        if(s.area>largestarea){
            largestarea = s.area;
            largestshape = "rectangle";
        }


        s = new Triangle(base, h);
        s.calculateArea();

        if(s.area>largestarea){
            largestarea = s.area;
            largestshape = "triangle";
        }

         // Largest Area
        System.out.println("\nLargest Area: " + largestarea);
        System.out.println("Shape: " + largestshape);


        sc.close();
    }
}