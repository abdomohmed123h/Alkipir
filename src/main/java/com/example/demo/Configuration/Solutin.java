package com.example.demo.Configuration;

import java.util.Arrays;

public class Solutin {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
         double outPout = 0.0;
        int [] merged_array= new int [nums1.length + nums2.length];

        for (int i = 0; i < nums1.length+nums2.length; i++) {
            if(i==nums1.length){
                merged_array[i] = nums2[i];
            }
          else {
              merged_array[i] = nums1[i];
            }


        }
        Arrays.sort(merged_array);
        if(merged_array.length%2==0){
            int index = merged_array.length/2;
            outPout =( merged_array[index] + merged_array[index+1])/2;
        }else  {
            outPout = merged_array[merged_array.length%2];
        }


   return outPout;
    }

    public static void main(String[] args) {

    }
}
