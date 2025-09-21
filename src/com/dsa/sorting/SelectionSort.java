package com.dsa.sorting;

import java.util.Arrays;

public class SelectionSort {

    public static void main(String[] args) {
        int arr[] = {13,46,24,52,20,9};
        selectionSort(arr);
    }

    /**
     *
     * @param arr
     *
     * selectionSort Code
     */
    public static void selectionSort(int arr[]){
        int n = arr.length;
        for(int i=0;i<n;i++)
        {
            int min = i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min = j;
                }
            }
            //swap
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
        //print arr using stream
        Arrays.stream(arr).forEach(val-> System.out.println(val));
    }
}
