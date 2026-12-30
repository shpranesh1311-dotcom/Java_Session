import java.util.*;

class itr2 {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Orange");

        ListIterator<String> itr = list.listIterator(list.size());

        System.out.println("Backward Direction: ");
        while(itr.hasPrevious()) {
            String result = itr.previous();
            System.out.println(result);
        }
        System.out.println("Forward Direction: ");
        while(itr.hasNext()) {
            String result = itr.next();
            System.out.println(result);
        }
        
    }
}