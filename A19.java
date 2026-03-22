// sum of the series Ex= 1+2+3+4+5+6+--------+n;

import java.util.Scanner;

public class A19 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            sum=sum+i;

        }
        System.out.println("sum of series is "+sum);

    }
    
}
