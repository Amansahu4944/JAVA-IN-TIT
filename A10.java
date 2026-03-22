import java.util.*;

public class A10 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        if(num1>num2){
            System.out.println("number 1 is greater");
        }
        else if(num1<num2){
            System.out.println("number 2 is grater than");
        }
        else{
            System.out.println("equal");
        }
        
    }
}