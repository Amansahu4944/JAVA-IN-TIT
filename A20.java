// sum of series using while loop
// ex=1+4+9+16+----------------+n^2=?

import java.util.Scanner;

public class A20 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        while(n>=0){

            sum=n*n+sum;
            n--;
        }
        System.out.println("the sum of all element is "+sum);
    }
    
}
