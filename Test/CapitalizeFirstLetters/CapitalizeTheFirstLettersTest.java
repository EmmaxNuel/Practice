package CapitalizeFirstLetters;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CapitalizeTheFirstLettersTest {


    @Test
    void SplitIamABoyTest() {
        CapitalizeTheFirstLetters capitalizeTheFirstLetters = new CapitalizeTheFirstLetters();
        String input = "i am a boy";
        String regex = " ";
        String[] expected = {"i","am","a","boy"};

       capitalizeTheFirstLetters.split(regex, input);
    }

}