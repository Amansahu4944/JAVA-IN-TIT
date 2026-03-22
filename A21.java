// sum of the series
// example= 1+1/2+1/3+1/4+1/5+------------------+1/n;

import java.util.Scanner;

public class A21 {
   public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    float sum=0;
    for(int i=1;i<=num;i++){
        sum=sum+1.0F/i;
        
    }
    System.out.println("sum of series is ="+ sum);
   }

    
}
