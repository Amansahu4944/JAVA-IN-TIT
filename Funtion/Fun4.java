// factorial of any number
package Funtion;

public class Fun4 {
    public static void fact(int n) {
        int tot = 1;
        for (int i = 1; i <= n; i++) {
            tot = tot * i;
        }
        System.out.println("factorial of a number is :" + tot);
    }

    public static void main(String[] args) {
        fact(5);
    }

}
