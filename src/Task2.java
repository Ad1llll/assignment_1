

import java.util.Scanner;

class Task2Solution {

    static int calls = 0;

    static int findMax(int[] arr, int n) {
        calls++;

        if (n == 1) {
            return arr[0];
        }

        int max = findMax(arr, n - 1);

        return Math.max(arr[n - 1], max);
    }

    static void readArray(Scanner sc, int[] arr, int index) {
        if (index == arr.length) {
            return;
        }

        arr[index] = sc.nextInt();
        readArray(sc, arr, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array must not be empty");
            return;
        }

        int[] arr = new int[n];

        readArray(sc, arr, 0);

        System.out.println(findMax(arr, n));
        System.out.println("Calls: " + calls);
    }
}
