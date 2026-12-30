
import java.util.*;

class StackExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stack<Integer> s = new Stack<>();

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            s.push(sc.nextInt());
        }

        System.out.println("Stack: " + s);

        System.out.print("Enter number to search: ");
        int num = sc.nextInt();

        int pos = s.search(num);

        if (pos != -1) {
            System.out.println("Position from top: " + pos);
        }
        else {
            System.out.println("Number not found");
        }

        System.out.println("Removed top number: " + s.pop());

        System.out.println("Remaining Stack: " + s);
    }
}
