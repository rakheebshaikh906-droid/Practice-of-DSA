package assigment;

//https://leetcode.com/problems/find-the-mirror-exception/description/
//4125. Find the Mirror Exception

import java.util.HashSet;
import java.util.Set;

public class FindTheMirrorException {
    static void main(String[] args) {
        int[]nums={19,18,18,18,91};
        System.out.println(mirror(nums));
    }
    static int mirror(int[]nums){
        int ans=-1;
        Set<Integer>set=new HashSet<>();
        for(int i : nums){
            set.add(i);
        }
        for(int i:nums){
            if(!set.contains(reverse(i))){
                ans=i;
            }
        }
        return ans;

    }
    static int reverse(int a){
        int rev=0;
        while(a>0){
            int digit=a%10;
            rev=rev*10+digit;
            a/=10;
        }
        return rev;
    }
}
