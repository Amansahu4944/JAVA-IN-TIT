
// palindrrom and reverse the number 
package Funtion;

import java.util.Scanner;

public class Fun10 {

    // Function to reverse a number
    public static int reverseNumber(int num) {
        int rev = 0;
        while (num > 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        return rev;
    }

    // Function to check palindrome
    public static boolean isPalindrome(int num) {
        int rev = reverseNumber(num);
        return num == rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int reversed = reverseNumber(n);
        System.out.println("Reversed number = " + reversed);

        if (isPalindrome(n)) {
            System.out.println(n + " is a Palindrome.");
        } else {
            System.out.println(n + " is NOT a Palindrome.");
        }
    }
}