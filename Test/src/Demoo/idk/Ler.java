package Demoo.idk;

import java.util.Arrays;

public class Ler {
    public static void main(String[] args) {

        int arr[] = {32, 32, 32, 32, 23, 54, 56, 67, 45, 45, 54, 23, 432, 5, 56, 775, 5, 34213, 4356456, 456, 456};

        for (int i = 0; i < arr.length; i++) {
            int j;
            for (j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    break;
                }

            }

            if (i == j) {
                System.out.println(arr[i]);

            }
        }
    }
}
