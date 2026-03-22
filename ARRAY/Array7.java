//count even and odd in 2d array

package ARRAY;

import java.util.Scanner;

public class Array7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();
        int arr[][] = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int odd=0;
        int even=0;
        for (int[] row : arr) {
            for (int element : row) {
               if(element%2==0){
                even++;
               }
               else{
                odd++;
               }
            }
            
        }
        System.out.println("number of evens are ="+even);
            System.out.println("number of odd are ="+odd);
    }
    
}
