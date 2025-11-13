package org.example;

import java.util.Arrays;

public class Swap {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(arr));
        swap(arr, 2, 3);
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
        System.out.println(Arrays.toString(arr));
    }


    static void swap(int[] arr1, int idx1, int idx2){
        int temp = arr1[idx1];
        arr1[idx1] = arr1[idx2];
        arr1[idx2] = temp;
    }

}
