// Problem: SIMPSTAT
// Platform: codechef
// Language: import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            // your code goes here
        }
    }
}
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/sorting-new/SORTING01/problems/SIMPSTAT?tab=Help
// Solved on: 2026-12-02T16:15:21.951Z

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            
            // Sort the array to easily identify lowest and highest measurements
            Arrays.sort(a);
            
            double sum = 0;
            // Sum up the elements after removing K lowest and K highest
            for (int i = k; i < n - k; i++) {
                sum += a[i];
            }

            // Calculate the average for the remaining N - 2K elements
            double average = sum / (n - 2 * k);
            System.out.printf("%.6f%n", average);
        }
    }
}