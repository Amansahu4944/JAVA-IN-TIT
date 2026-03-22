import java.util.Scanner;

public class A14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String id="Amansahu";
        String password="78965";
        String uid=sc.nextLine();
        String pass=sc.nextLine();

        if(uid.equals(id) && pass.equals(password)){
            System.out.println("WELCOME");
        }
        else{
            System.out.println("error");
        }
    }
}
