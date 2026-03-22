// sum of the series like
/*
1) 1+2+3+----------------+n
2) 1+1/2+1/3+1/4+1/5+---------+1/n;
 */

package Funtion;

public class Fun9 {

    public static void fun1(int n){
        int sum=0;
        for(int i=1;i<=n;i++){
            sum=sum+i;
             
        }
        System.out.println(sum);
    }

    public static void fun12(int n){
        float sum=0;
        for(int i=1;i<=n;i++){
            sum=sum+1F/i;
          
        }
        System.out.println(sum);
    }

    public static void main(String[] args) {
        fun1(5);
        fun12(5);
        
    }
    
}
