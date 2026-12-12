class Main {
    public static void main(String[] args) {
        int a = 12, b = 18;

        for (int i = a < b ? a : b; i >= 1; i--) {
            if (a % i == 0 && b % i == 0) {
                System.out.println(i);
                break;
            }
        }
    }
}