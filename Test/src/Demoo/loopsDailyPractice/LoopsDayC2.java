package Demoo.loopsDailyPractice;

public class LoopsDayC2 {
    public static void main(String[] args) {
//
//        int num = 12234;
//        int count = 0;
//        int sum = 0;
//        for(; num > 0; num = num / 10){
//
//             count  = num % 10;
//             sum = sum + count;
//        }
//
//        System.out.println(sum);
//
//    int num =1234;
//    int sum = 0;
//    int count = 0;
//        while (num > 0){
//            count = num % 10;
//
//            sum = sum + count;
//
//
//
//            num = num / 10;
//
//        }
//
//        System.out.println(sum);
//    }
//}

        int num = 1234;
        int count = 0;
        int sum = 0;

        do {
            count = num % 10;
            sum = sum + count;
            num = num / 10;
        } while (num > 0);
        System.out.println(sum);
    }
}