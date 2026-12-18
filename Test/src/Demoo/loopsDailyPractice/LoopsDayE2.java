package Demoo.loopsDailyPractice;

public class LoopsDayE2 {
    public static void main(String[] args) {
//        int count = 0;
//        for (int i = 1; i <= 5; i++){
//            int sqr = i * i;
//            count = count + sqr;
//            System.out.println(sqr);
//        }
//        System.out.println(count);

//        int i = 1;
//        int count = 0;
//        do {
//            int sqr = i * i;
//            System.out.println(sqr);
//            count += sqr;
//            i++;
//        } while (i <= 5);
//
//        System.out.println(count);
        int i = 1;
        int count  =  0;
        int sqr;
        while (i <= 5){
            sqr = i * i;
            count += sqr;
            System.out.println(sqr);
            i++;
        }
        System.out.println(count);
    }
}