package assigment;

//https://leetcode.com/problems/second-largest-digit-in-a-string/description/?envType=daily-question&envId=2027-01-02
//1796. Second Largest Digit in a String

import java.util.HashSet;
import java.util.Set;

public class SecondLargestDigitInAString {
    static void main(String[] args) {
        String s = "dfa12321afd";
        System.out.println(secondHighest(s));
    }
    public static int secondHighest(String s) {
        int[]arr=s.chars().filter(Character::isDigit).map(c->c-'0').toArray();
        Set<Integer> set=new HashSet<>();
        for(int i : arr){
            set.add(i);
        }
        if(set.size()<2) return -1;
        int fMax=-1;
        int sMax=-1;
        for(int i : set){
            if(i>fMax){
                sMax=fMax;
                fMax=i;
            }else if(i>sMax){
                sMax=i;
            }
        }
        return sMax;

    }
}

//optimal
//public int secondHighest(String s) {
//
//    int max = -1;
//    int secondMax = -1;
//
//    for (char c : s.toCharArray()) {
//
//        if (Character.isDigit(c)) {
//            int digit = c - '0';
//
//            if (digit > max) {
//                secondMax = max;
//                max = digit;
//            }
//            else if (digit < max && digit > secondMax) {
//                secondMax = digit;
//            }
//        }
//    }
//
//    return secondMax;