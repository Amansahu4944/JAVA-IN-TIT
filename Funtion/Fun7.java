// a=9 , b=7
package Funtion;

public class Fun7 {

    public static void fun(int a, int b){
        int c=2;
        b=b%c;
        a=a%c;
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        fun(9, 7);
    }

    
}