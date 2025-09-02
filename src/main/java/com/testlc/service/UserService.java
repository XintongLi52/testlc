package com.testlc.service;

import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
public class UserService {
    public int add(int a, int b) {
        return a + b;
    }

    //"a test     input                     " -> a%20test%20input
    public String exchangeURL(String str, int strLen) {
        int wholeLength = str.length();
        char[] strList = str.toCharArray();
        int i = wholeLength - 1;
        int j = strLen - 1;
        while (i >= 0 && j >= 0) {
            if (strList[j] != ' ') {
                strList[i] = strList[j];
                i--;
                j--;
            } else {
                strList[i] = '0';
                strList[i - 1] = '2';
                strList[i - 2] = '%';
                i -= 3;
                while (j > 0 && strList[j] == ' ') {
                    j--;
                }
            }
        }
        return new String(strList).substring(i + 1);
    }

    /* Given a string, write a function to determine if it is a permutation of a palindrome.
    A palindrome is a word or phrase that reads the same forwards and backwards. The string may include spaces and is case-insensitive.
    Ignore spaces and non-alphabetic characters. */
    public boolean isPermOfAPalindrome(String str){
        //palindrome characteristic
        //all character appear twice/one appear third

        //preprocess string
        str.replace(" ", "");

        //use a hashset to count
        HashSet<Character> set = new HashSet<>();
        for(char c : str.toCharArray()){
            if(set.contains(c)){
                set.remove(c);
            }
            else{
                set.add(c);
            }
        }
        return set.size() <= 1? true : false;
    }

    //abccab
    public int countPalindrome(String str){
        int count = 0;
        for(int c=0; c<str.length(); c++){
            int l = c;
            int r = c;
            while(l >=0 && r < str.length()){
                if(str.charAt(l) == str.charAt(r)){
                    count++;
                    l--;
                    r++;
                }
                else break;
            }
        }
        for(int c = 1; c<str.length(); c++){
            int l = c-1;
            int r = c;
            while(l >=0 && r < str.length()){
                if(str.charAt(l) == str.charAt(r)){
                    count++;
                    l--;
                    r++;
                }
            }
        }
        return count;
    }

}
