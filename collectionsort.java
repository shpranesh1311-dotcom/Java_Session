import java.util.*;
public class iterator{
    public static void main(String[] args){
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(80);
        marks.add(75);
        marks.add(60);
        marks.add(50);
        marks.add(52);

        Collections.sort(marks);
        System.out.println("Ascending Order: " +marks);

        Collections.sort(marks, Collections.reverseOrder());
        System.out.println("Descending Order: " +marks);
        
    }
}