public class Main{

    static void greeting() {
        System.out.println("Welcome");
    }

    void display() {
        System.out.println("Have a nice day");
    }

    public static void main(String[] args) {
        greeting();

        Main d1 = new Main();
        d1.display();
    }
}
