package org.example.util;

import java.util.Scanner;

public class InputUtil {
    private static Scanner sc = new Scanner(System.in);

    public static int getInt() {
        while (!sc.hasNextInt()) {
            System.out.println("Enter number!");
            sc.next();
        }
        return sc.nextInt();
    }
}
