import java.util.Scanner;

public class A16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        int num1=sc.nextInt();
        System.out.println("enter second number");
        int num2=sc.nextInt();
        System.out.println("enter opertor");
        String op=sc.next();

        switch (op) {
            case "+":{
               int tot= num1+num2;
               System.out.println(tot);

                 break;
            }
            case "-":{
               int tot= num1-num2;
               System.out.println(tot);

                 break;
            }
            case "*":{
               int tot= num1*num2;
               System.out.println(tot);

                 break;
            }
            case "/":{
               int tot= num1/num2;
               System.out.println(tot);

                 break;
            }
           
                
                
        
            default:
            System.out.println("WRONG");
                break;
        }
    }
}
