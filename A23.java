import java.util.Scanner;

public class A23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        for (int i = 1; i < 11; i++) {
            x = x + 2;
        }
        System.out.println(x);
    }
}
