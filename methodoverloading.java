public class methodoverloading{
    static int add(int a, int b){
        return a+b;
    }
    static int add(int a, int b, int c){
        return a+b+c;
    }
    static int mul(int a, int b){
        return a*b;
    }
    public static void main(String[] args){
        System.out.println(add(10,50));
        System.out.println(mul(7,8));
    }
}