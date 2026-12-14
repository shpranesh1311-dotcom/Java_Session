class aaccess{
    public static void main(String[] args){
        int[] a = {1, 2, 3, 4, 5};
        System.out.println("Method 1:");
        for (int i = 0; i < a.length; i++){  
            System.out.println(a[i]);
        }
        int[] b = new int[3];
        b[0] = 10;
        b[1] = 20;
        b[2] = 30;
        System.out.println("Method 2:");
        for (int i = 0; i < b.length; i++){
            System.out.println(b[i]);
        }
    }
}