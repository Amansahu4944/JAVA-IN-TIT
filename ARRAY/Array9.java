// Addition of matrix 

package ARRAY;

import java.util.Scanner;

public class Array9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr1[][] = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr1[i][j] = sc.nextInt();
            }
        }

        int arr2[][] = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr2[i][j] = sc.nextInt();
            }
        }

        int arr3[][] = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr3[i][j] = sc.nextInt();
            }
        }

        for (int r = 0; r <= 2; r++) {
            for (int c = 0; c <= 2; c++) {
                arr1[r][c] = sc.nextInt();
                arr2[r][c] = sc.nextInt();
            }
        }

        for (int r = 0; r <= 2; r++) {
            for (int c = 0; c <= 2; c++) {
                arr3[r][c] = arr1[r][c] - arr2[r][c];
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println(arr3[i][j]);
            }
        }

    }
}
