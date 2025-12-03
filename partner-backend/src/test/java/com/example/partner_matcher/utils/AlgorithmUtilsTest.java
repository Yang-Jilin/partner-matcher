package com.example.partner_matcher.utils;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootTest
class AlgorithmUtilsTest {

    @Test
    void minDistance() {
        String word1 = "hella";
        String word2 = "hello";
        int i = AlgorithmUtils.minDistance(word1, word2);
        System.out.println(i);
    }


    @Test
    void minTagDistance() {
        List<String> list = Arrays.asList("Java", "C++", "Python");
        List<String> list1 = Arrays.asList("Java", "C++", "C");
        List<String> list2 = Arrays.asList("Java", "C", "Python");
        int i = AlgorithmUtils.minTagDistance(list, list1);
        int i2 = AlgorithmUtils.minTagDistance(list, list2);
        System.out.println(i);
        System.out.println(i2);
    }
}