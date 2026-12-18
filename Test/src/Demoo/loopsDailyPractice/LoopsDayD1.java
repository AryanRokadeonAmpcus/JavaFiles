package Demoo.loopsDailyPractice;


        public class LoopsDayD1 {
            public static void main(String[] args) {

                int num = 2345456;
                int count = 0;
                int odd = 0;
                int even = 0;

                for (; num > 0; num = num / 10) {

                    int digit = num % 10;

                    if (digit % 2 == 0) {
                        even++;
                    }

                    if (digit % 2 != 0) {
                        odd++;
                    }

                    count++;
                }

                System.out.println("Even digits: " + even);
                System.out.println("Odd digits: " + odd);
                System.out.println("Total digits: " + count);
            }
        }