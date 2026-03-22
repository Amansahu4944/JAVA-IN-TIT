package ARRAY;

import java.util.Scanner;

public class Array1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        String arr1[] = new String[n];
        int arr2[] = { 2, 3, 6, 7, 2, 8, 3 };
        arr[1] = 4;
        arr[2] = 5;
        arr[4] = 45;

        System.out.println(arr);
        System.out.println(arr1);
        System.out.println(arr2);
    }

}
