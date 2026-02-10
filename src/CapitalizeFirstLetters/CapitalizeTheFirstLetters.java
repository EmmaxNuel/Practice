package CapitalizeFirstLetters;

import java.util.Arrays;

public class CapitalizeTheFirstLetters {

    public void split(String regex, String input) {
        String output = "";
        String[] words = input.split(regex);
        for(String word: words){
           String firstLetter = word.substring(0, 1).toUpperCase();
           String secondLetter = word.substring(1);
           output += firstLetter + secondLetter+" ";
        }
        System.out.println(output);
    }


}
