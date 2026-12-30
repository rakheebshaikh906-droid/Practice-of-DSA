package Assigment;

//https://leetcode.com/problems/kth-distinct-string-in-an-array/description/?envType=daily-question&envId=2026-12-30
//2053. Kth Distinct String in an Array

import java.util.HashMap;
import java.util.Map;

public class KthDistinctStringInAnArray {
    static void main(String[] args) {
        String[]arr={"d","b","c","b","c","a"};
        int k=2;
        System.out.println(kthDistinct(arr,k));

    }
    public static String kthDistinct(String[] arr, int k) {
        Map<String,Integer>freq=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            freq.put(arr[i],freq.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(freq.get(arr[i])==1){
                k--;
            }
            if(k==0){
                return arr[i];
            }
        }
        return "";
    }
}
