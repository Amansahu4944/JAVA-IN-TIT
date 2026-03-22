import java.util.Scanner;

public class A12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cn, oop, dbms, cd, ml;
        cn = sc.nextInt();
        oop = sc.nextInt();
        dbms = sc.nextInt();
        cd = sc.nextInt();
        ml = sc.nextInt();

        float per = (cn + oop + dbms + cd + ml) / 5;

        if (per > 90) {
            System.out.println("A+");
        } else if (per > 75) {
            System.out.println("A");
        } else if (per > 60) {
            System.out.println("B+");

        } else if (per > 50) {
            System.out.println("B");
        } else {
            System.out.println("fail");
        }

    }
}
