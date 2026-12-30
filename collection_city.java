import java.util.*;
public class collection{
    public static void main(String[] args){
        ArrayList<String> city = new ArrayList<>();
        city.add("Coimbatore");
        city.add("Tirupur");
        city.add("Theni");
        city.add("Madurai");
        city.add("Sivakasi");
        city.add("Namakkal");
        System.out.println("Cities:" + city);
        System.out.println("City count:" + city.size());
    }
}