package Demoo.loopsDailyPractice;

public class LoopsDayB2 {
    public static void main(String[] args) {

//        int even = 0;
//        for (int i = 0; i <= 100; i++){
//            if ( i % 2 == 0){
//
//                even = even + i;
//            }
//        }
//        System.out.println(even);
//
//    }
//}
//
//        int even = 0;
//        int i = 0;
//        do {
//            if (i % 2 == 0){
//                even  = even + i;
//
//            }
//            i++;
//            System.out.println(even);
//
//        } while (i <= 100);
//    }
//
//}

        int even = 0;
        int i = 0;

        while (i <= 100) {

            if (i % 2 == 0) {
                even = even + i;
            }
            i++;
        }
        System.out.println(even);

    }
}