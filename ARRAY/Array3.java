// print the sum of all element of an array
package ARRAY;

import java.util.Scanner;

public class Array3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            sum=sum+arr[i];
        }
        System.out.println("sum of all element is ="+sum);
    }
    
}
