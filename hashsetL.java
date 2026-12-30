import java.util.*;
class hashset{
    public static void main(String[] args){
        LinkedHashSet<String> movie = new LinkedHashSet<>();
        movie.add("Nanban");
        movie.add("BKU");
        movie.add("AOT");
        movie.add("BKU");
        movie.add("Thozha");
        movie.add("Veeram");

        System.out.println(movie);
        System.out.println("Does BKU movie available?: "+movie.contains("BKU"));
        movie.remove("Veeram");
        System.out.println("Final movie list: "+movie);
        System.out.println("Movie count:"+movie.size());

        
    }
}