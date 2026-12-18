package Demoo.loopsDailyPractice;

public class LoopsDayF1 {
    public static void main(String[] args) {

        int a = 3245435;
        int b = 100000;
        for (; a > 0; a = a / b) {
            int digit = a % b;

            System.out.print(digit);

        }
    }

}

