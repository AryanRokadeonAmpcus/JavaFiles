package Demoo.idk;

import java.util.LinkedList;
import java.util.List;


public class Damoo {
    public static void main(String[] args) {

        LinkedList<Integer> nums = new LinkedList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9, 9, 10, 22, 2, 2, 3, 4, 5, 10, 43, 56, 645, 6, 46756, 75, 567));

//        for (int num : nums){
//            System.out.println(num);
//        }

//        for (int i = 0; i < nums.size(); i++){
//            int j;
//            for (j = 0; j <= i; j++){
//                if (nums.get(i) == nums.get(j)){
//                    break;
//                }
//
//                if (i == j){
//                    System.out.println(nums.get(i));
//                }
//            }
//        }
        nums.stream()
                .distinct()
                .sorted()
                .forEach(System.out::println);
    }
}
