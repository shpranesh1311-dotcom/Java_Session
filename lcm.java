class Main {
    public static void main(String[] args) {
        int a = 4, b = 6;

        int i = (a > b) ? a : b;

        while (true) {
            if (i % a == 0 && i % b == 0) {
                System.out.println(i);
                break;
            }
            i++;
        }
    }
}