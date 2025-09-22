package com.dsa.sorting;

import java.util.Arrays;

public class InsertionSort {

    public static void main(String[] args) {
        int arr[] = {13,46,24,52,20,9};
        insertionSort(arr);
    }

    /**
     *
     * @param arr
     * Insertion Sort
     */
    private static void insertionSort(int[] arr) {
        int n = arr.length;

        for(int i=0;i<n;i++){
            int j=i;
            while(j>0 && arr[j-1]>arr[j]){
                int temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;
                j--;
            }
        }

        Arrays.stream(arr).forEach(val-> System.out.println(val));
    }
}
