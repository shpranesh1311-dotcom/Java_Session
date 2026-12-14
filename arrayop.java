class Main {
    public static void main(String[] args) {

        int[] arr = new int[5];

        // Insertion
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        int n = 5;

        System.out.println("After Insertion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // Update
        arr[2] = 35;

        System.out.println("\nAfter Update:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // Deletion
        int pos = 1;

        for (int i = pos; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        n--;

        System.out.println("\nAfter Deletion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // Searching
        int key = 40;

        System.out.println("\nSearching:");

        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                System.out.println("Found at index: " + i);
                break;
            }
        }
    }
}
