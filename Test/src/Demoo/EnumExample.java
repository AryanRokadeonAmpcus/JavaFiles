package Demoo;

import java.util.Scanner;

import static Demoo.weeks.*;

enum weeks {
    SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
}

public class EnumExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().trim().toUpperCase();


        switch (Demoo.weeks.valueOf(input)) {
            case SUNDAY:
                System.out.println("YAYYY!! its Sunday");
                break;

            case MONDAY:
                System.out.println("Its Monday");
                break;

            case TUESDAY:
                System.out.println("Its Tuesday");
                break;

            case WEDNESDAY:
                System.out.println("Its Wednesday");
                break;

            case THURSDAY:
                System.out.println("Its Thursday");
                break;

            case FRIDAY:
                System.out.println("Its FRIDAY");
                break;

            case SATURDAY:
                System.out.println("YAYYY!! Its Saturday");
                break;

            default:
                System.out.println("Ye kya dala tune");

        }

        System.out.println(sc);
    }
}