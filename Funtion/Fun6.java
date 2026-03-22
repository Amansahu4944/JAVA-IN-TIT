
//a=9, b=7, c=20  
package Funtion;

public class Fun6 {

    public static void fun1(int a, int b, int c) {
        if ((a + b) < (b - a)) {
            c = 4 + b;
            b = c + c + b;
        } else {
            c = (a + 3) ^ a;
            c = (10 & 8) + b;
        }
        System.out.println(a + b + c);
    }

    public static void main(String[] args) {
        fun1(9, 7, 20);
    }

}
