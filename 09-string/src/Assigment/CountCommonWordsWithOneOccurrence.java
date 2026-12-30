package Assigment;

//https://leetcode.com/problems/count-common-words-with-one-occurrence/description/
//2085. Count Common Words With One Occurrence

import java.util.HashMap;
import java.util.Map;

public class CountCommonWordsWithOneOccurrence {
    static void main(String[] args) {
        String [] words1={"leetcode","is","amazing","as","is"};
        String [] words2={"amazing","leetcode","is"};
        System.out.println(countWords(words1,words2));
    }
    public static int countWords(String[] words1, String[] words2) {
        int ans=0;
        Map<String,Integer>freq=new HashMap<>();
        Map<String,Integer>freq2=new HashMap<>();

        for(int i=0;i<words1.length;i++){
            freq.put(words1[i], freq.getOrDefault(words1[i],0)+1);
        }
        for(int i=0;i<words2.length;i++){
            freq2.put(words2[i],freq2.getOrDefault(words2[i],0)+1);
        }
        for(int i=0;i<words1.length;i++){
            for(int j=0;j<words2.length;j++){
                if(words1[i].equals(words2[j])&& freq.get(words1[i])==1 && freq2.get(words2[j])==1){
                    ans++;
                }
            }
        }
        return ans;

    }
}
