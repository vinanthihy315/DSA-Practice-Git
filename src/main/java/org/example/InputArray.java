package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class InputArray {
    public static void main(String[] args) {
        // array of primitives
        Scanner in = new Scanner(System.in);
        int[] arr = new int[5];
        arr[0] = 23;
        arr[1] = 234;
        arr[2] = 243;
        arr[3] = 24353;
        arr[4] = 23543;
        System.out.println(arr[3]);


//
//        for (int i=0; i< arr.length; i++){
//            arr[i] = in.nextInt();
//        }

//
//        for (int i=0; i< arr.length; i++){
//            System.out.print(arr[i] + " ");
//        }

//
//        for (int num : arr) {// for every element in the array print the element
//            System.out.print(num + " ");
//        }
//
//        System.out.println(arr[5]);// index out of bounds error
//

        System.out.println(Arrays.toString(arr));

// array of objects
        String[] str = new String[4];
//        str[1] = "qweqe";
        for (int i=0; i< str.length; i++){
            str[i] = in.next();
        }

//        for (String s : str) {
//            System.out.println(s);
//        }

        System.out.println(Arrays.toString(str));
    }
}
