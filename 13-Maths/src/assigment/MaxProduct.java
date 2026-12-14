package Assigment;

//https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/?source=submission-noac
//3732. Maximum Product of Three Elements After One Replacement

import java.util.*;
class MaxProduct {
    static void main(String[] args) {
        int[]nums={-5,-2,-4,3};
    }
    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] < 0) {
                nums[i] = nums[i] * (-1);
            }
            if (nums[i] > max1) {
                max2 = max1;
                max1 = nums[i];
            } else if (nums[i] > max2) {
                max2 = nums[i];
            }
        }
        long ans = (long) max1 * max2 * 100000;

        return ans;
    }

}
