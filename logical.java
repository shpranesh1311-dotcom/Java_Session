public class logical{
    public static void main(String[] args){
        int attendance = 80;
        boolean feepaid = true;
        System.out.println(attendance>75 && feepaid);

        boolean hasid = false;
        boolean haspass = false;
        System.out.println( hasid || haspass);

        boolean isabsent = true;
        System.out.println(!isabsent);
    }
}        
