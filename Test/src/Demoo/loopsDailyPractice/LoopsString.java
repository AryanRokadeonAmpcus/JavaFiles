//package Demoo.loopsDailyPractice;
//
//public class LoopsString {
//    public static void main(String[] args) {
//
//        String str = "KokanKada";
//
//        for (int i = 1; i <= str.length(); i++){
//                System.out.println(i+str);
//            }
//        }
//    }
package Demoo.loopsDailyPractice;

public class LoopsString {
    public static void main(String[] args) {

        String str = "KokanKada";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);
            int count = 0;

            for (int j = 0; j < str.length(); j++) {

                if (ch == str.charAt(j)) {
                    count++;
                }
            }

            System.out.println(ch + " = " + count);
        }
    }
}
