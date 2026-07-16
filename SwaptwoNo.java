//Java Program to Swap Two Numbers
//Given two integers m and n. The goal is to interchange the values of two variables using different approaches in Java.

import java.util.*;
public class SwaptwoNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter first number: ");
        int m = sc.nextInt();

        System.out.print("Enter second number: ");
        int n = sc.nextInt();

        // Swapping using a temporary variable
        int temp = m;
        m = n;
        n = temp;

        // Output
        System.out.println("After swapping (using temporary variable):");
        System.out.println("First number: " + m);
        System.out.println("Second number: " + n);

        // Swapping without using a temporary variable
        m = m + n;
        n = m - n;
        m = m - n;

        // Output
        System.out.println("After swapping (without using temporary variable):");
        System.out.println("First number: " + m);
        System.out.println("Second number: " + n);

        sc.close();
    }
}
