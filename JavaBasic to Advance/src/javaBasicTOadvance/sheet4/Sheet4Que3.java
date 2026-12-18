package javaBasicTOadvance.sheet4;

import java.security.DrbgParameters;
import java.util.Scanner;

public class Sheet4Que3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String ap = sc.nextLine();

        String rev = "";

        for (int i = ap.length() - 1; i >= 0; i--) {

            rev = rev + ap.charAt(i);

        }

        if (ap.equals(rev)) {
            System.out.println("Palindrome String");
        } else {
            System.out.println("Not Palindrome String");
        }
    }
}