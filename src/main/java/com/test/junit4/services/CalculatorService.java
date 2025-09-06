package com.test.junit4.services;

import java.util.Arrays;

public class CalculatorService {

    public static int addTwoNumbers(int a, int b){
        return  a + b;
    }

    public static int sumOfAnyNumbers(int ...numbers){
        int sum = Arrays.stream(numbers).sum();
        return  sum;
    }
}
