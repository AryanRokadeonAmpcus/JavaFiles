package Demoo;

import java.util.Scanner;

public class SwitchCase1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num  = sc.nextInt();

        switch (num){
            case 1 :
                System.out.println("Its a one");
                break;
            case 2:
                System.out.println("Its a two");
                break;
            case 3:
                System.out.println("Its a three");
                break;
            case 4:
                System.out.println("Its a four ");
                break;
            case 5:
                System.out.println("Its a five");
                break;

            default:
                System.out.println("Its not present in the number");
        }
        System.out.println(sc);
    }
}
