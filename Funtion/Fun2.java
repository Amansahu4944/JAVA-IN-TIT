// Area of trangle with funtion
package Funtion;

public class Fun2 {

    public static void area(float l,float b){
        float area=0.5F *l *b;
        System.out.println("area of trangle is :"+area);

    }

    public static int cube(int num){
        int cu=num*num*num;
        return cu;

    }

    public static void max(int a, int b){
        if(a>b){
            System.out.println("a is greater");
        }
        else {
            System.out.println("b is grater");
        }
    }
    public static void main(String[] args) {
        area(5, 4);
        System.out.println("the cube of given number is "+cube(5));
        max(5, 9);
        
    }


    
}
