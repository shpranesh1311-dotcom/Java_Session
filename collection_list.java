import java.util.*;
public class ShoppingList {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Milk");
        list.add("Bread");
        list.add("Eggs");
        list.add("Apples");
        list.add("Rice");
        list.add("Coffee");

        System.out.println("Initial Shopping List: " + list);

        list.set(1, "Butter");
        System.out.println("After updating 2nd item: " + list);

        System.out.println("Does 'Rice' exist? " +  list.contains("Rice"));

        list.remove(3);

        System.out.println("Final Shopping List: " + list);
    }
}
