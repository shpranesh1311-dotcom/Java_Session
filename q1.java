class Std_calculator{
    void calculate(int m1, int m2, int m3){
        int total = m1+m2+m3;
        int avg = total / 3;
        System.out.println("Total of 3 subjects: " +total);
        System.out.println("Average of 3 subjects: "+avg);
    }

    void calculate(int m1, int m2, int m3, int m4){
        int total = m1+m2+m3+m4;
        int avg = total / 4;
        System.out.println("Total of 4 subjects: " +total);
        System.out.println("Average of 4 subjects: "+avg);
    }
     
    void calculate(int m1,int m2,int m3,int m4,int m5){
        int total = m1+m2+m3+m4+m5;
        int avg = total / 5;
        System.out.println("Total of 5 subjects: " +total);
        System.out.println("Average of 5 subjects: "+avg);
    }
}

class q1{
    public static void main(String[] args){
        Std_calculator s1 = new Std_calculator();
        s1.calculate(10,20,30);
    }
}