/*
Sum of the series 
Ex=1/1+1/4+1/9+---------------------------+1/n^2=?
*/

import java.util.Scanner;

public class A22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        float sum = 0;
        for (int i = 1; i <= num; i++) {
            sum = sum + 1.0F / (i * i);
        }
        System.out.println("the sum of the series is " + sum);
    }
}
