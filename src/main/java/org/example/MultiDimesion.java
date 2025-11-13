package org.example;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class MultiDimesion {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        /*
        1 2 3
        4 5 6
        7 8 9
         */

//        int[][] arr = new int[3][];


        int[][] arr2D = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };


        //input

//        for(int i=0; i< arr2D.length; i++){
//            arr2D[i][] = in.nextInt();
//        }

        //Input
        for (int row = 0; row < arr2D.length; row++) {
            //for each column in every row
            for (int col = 0; col < arr2D[row].length; col++) {
                arr2D[row][col] = in.nextInt();
            }
        }

        //Output
//        for (int row = 0; row < arr2D.length; row++) {
//            //for each column in every row
//            for (int col = 0; col < arr2D[row].length; col++) {
//                System.out.print(arr2D[row][col] + " ");
//            }
//            System.out.println();
//        }


//        for (int[] ints : arr2D) {
//            //for each column in every row
//            for (int col = 0; col < ints.length; col++) {
//                System.out.print(ints[col] + " ");
//            }
//            System.out.println();
//        }

        for (int row=0; row < arr2D.length; row++){
            System.out.println(Arrays.toString(arr2D[row]));
        }
    }
}
