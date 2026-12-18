package Demoo.loopsDailyPractice;

public class LoopsDayC3 {
    public static void main(String[] args) {
//        int num = 6542786;
//        int min = 9;
//        int max = 0;
//        for (; num > 0; num = num / 10) {
//
//        int digit = num % 10;
//        if (digit < min)
//            min = digit;
//
//        if (digit > max)
//            max = digit;
//        }
//        System.out.println(min);
//        System.out.println(max);
//
//        int num = 23445268;
//        int min = 9;
//        int max = 0;
//
//        while(num > 0){
//            int digit = num % 10;
//
//            if(digit < min)
//                min  = digit;
//            if(digit > max)
//                max = digit;
//            num = num / 10;
//        }
//        System.out.println(min);
//        System.out.println(max);

        int num = 124325;
        int min = 9;
        int max = 0;

        do {
            int digit = num % 10;
            if (digit < min)
                min = digit;
            if (digit > max)
                max = digit;
            num = num / 10;
        }while (num > 0);
        System.out.println(min);
        System.out.println(max);
    }
}