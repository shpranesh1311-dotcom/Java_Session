class demo{
    public static void main(String[] args){
        String s1 = "Java";
        String s2 = "ABC";
        String s3 = new String("Java");
        String s4 = "JAVA";
        System.out.println(s1==s2);
        System.out.println(s1.equals(s3));
        System.out.println(s1.equalsIgnoreCase(s4));
    }
}