// find absolute number
package Funtion;

public class Fun3 {

    public static void abs(int num){
        if(num>0){
            System.out.println("absolute number is "+num);
        }
        else{
            System.out.println("absolute number is "+ (-1*num));
        }
    }
    public static void main(String[] args) {
        abs(-5);
        
    }
}
