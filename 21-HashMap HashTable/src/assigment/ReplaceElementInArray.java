package assigment;

//https://leetcode.com/problems/replace-elements-in-an-array/?envType=daily-question&envId=2026-12-10
//2295. Replace Elements in an Array

import java.util.Arrays;
import java.util.HashMap;
public class ReplaceElementInArray {
    static void main(String[] args) {
        int[]nums={1,2,4,6};
        int[][]operations={
                {1,3},
                {4,7},
                {6,1}
        };
        System.out.println(Arrays.toString(arrayChange(nums,operations)));
    }
    public static int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int oldVal=operations[i][0];
            int newVal=operations[i][1];

            int index=map.get(oldVal);
            nums[index]=newVal;

            map.remove(oldVal);
            map.put(newVal,index);
        }
        return nums;
    }
}
