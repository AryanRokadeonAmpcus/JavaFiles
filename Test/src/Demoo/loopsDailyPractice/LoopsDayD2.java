package Demoo.loopsDailyPractice;

public class LoopsDayD2 {
    public static void main(String[] args) {

        int num = 234553455;
        int temp = num;

        int same = 0;
        int notSame = 0;

        for (; num > 0; num = num / 10) {

            int digit = num % 10;
            int count = 0;

            for (int n = temp; n > 0; n = n / 10) {

                int d = n % 10;

                if (digit == d) {
                    count++;
                }
            }

            if (count > 1) {
                same++;
            } else {
                notSame++;
            }
        }

        System.out.println("Repeated digit occurrences: " + same);
        System.out.println("Non-repeated digit occurrences: " + notSame);
    }
}