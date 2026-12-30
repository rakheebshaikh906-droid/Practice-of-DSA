package Assigment;

//https://leetcode.com/problems/uncommon-words-from-two-sentences/description/
//884. Uncommon Words from Two Sentences

import java.util.*;

public class UncommonWordsFromTwoSentences {
    static void main(String[] args) {
        String s1="this apple is sweet";
        String s2="this apple is sour";
        System.out.println(Arrays.toString(uncommonFromSentences(s1,s2)));

    }
    public static String[] uncommonFromSentences(String s1, String s2) {
        String[]arr1=s1.split(" ");
        String[]arr2=s2.split(" ");
        Map<String,Integer> freq = new HashMap<>();
        for(int i=0;i<arr1.length;i++){
            freq.put(arr1[i], freq.getOrDefault(arr1[i],0)+1);
        }
        for(int i=0;i<arr2.length;i++){
            freq.put(arr2[i], freq.getOrDefault(arr2[i],0)+1);
        }
        List<String> ans = new ArrayList<>();
        for(String i : freq.keySet()){
            if(freq.get(i)==1){
                ans.add(i);
            }
        }
        return ans.toArray(new String[0]);

    }
}
