package com.dsa.array;

public class LargestEleInArray {

    public static void main(String[] args) {
        int arr[] = {4,10,3,13,1,9};
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("The max value in the given arr is :"+max);
    }

}
