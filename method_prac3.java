
class Area {

    void calculate(double r) {
        System.out.println("Area of Circle: " + (3.14 * r * r));
    }

    void calculate(int l, int b) {
        System.out.println("Area of Rectangle: " + (l * b));
    }

    void calculate(float a) {
        System.out.println("Area of square: " + (a*a));
    }

    public static void main(String[] args) {

        Area a = new Area();

        a.calculate(5.0);       n 
        a.calculate(10, 5);
        a.calculate(4.0f); 
}
