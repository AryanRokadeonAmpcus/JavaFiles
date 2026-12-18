package javacollections.arraylist;

import java.util.ArrayList;
import java.util.HashSet;

public class ArrayList1 {
    public static void main(String[] args) {

//        HashSet<Integer> nums  = new HashSet<>();
//        nums.add(6);
//        nums.add(6);
//        nums.add(6);
//        nums.add(6);
//        nums.add(6);
//
//        nums.remove(6);
//        nums.add(23);
//        System.out.println(nums);
//
//        ArrayList<Double> nums = new ArrayList<>();
//
//        nums.add(123.7);
//        nums.add(123.);
//        nums.add(123.);
//        nums.add(123.56);
//        nums.add(123.2);
//
//        nums.set(1, 2344.4);
//
//        try {
//            nums.set(12, 234.3);
//        } catch (Exception e) {
//
//            System.out.println("Array out of bound");
//        } finally {
//            System.out.println("Done");
//        }
//        System.out.println(nums);
//
//        System.out.println(nums.get(2));
//        nums.clear();
//        System.out.println(nums);



        // Create a HashSet object called numbers
        HashSet<Integer> numbers = new HashSet<Integer>();

        // Add values to the set
        numbers.add(4);
        numbers.add(7);
        numbers.add(8);

        // Show which numbers between 1 and 10 are in the set
        for (int i = 1; i <= 10; i++) {
            if (numbers.contains(i)) {
                System.out.println(i + " was found in the set.");
            } else {
                System.out.println(i + " was not found in the set.");
            }
        }
    }
}