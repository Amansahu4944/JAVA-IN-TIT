// a=6, b=9, c=2
package Funtion;

public class Fun8 {

    public static void fun(int a, int b, int c){
        for( c=4;c<=8;c++){
            a=a+11+b;
            a=c+3+b;
        }
        b=5+10+a;
        a=10+8+a;
        for(c=2;c<=5;c++){
            a=(10+2)&a;
            b=(3+4)& a;

        }
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        fun(6, 9, 2);
    }
    
}
