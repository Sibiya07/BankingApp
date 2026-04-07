package com.virtusa.util;

public class AccountGenerator {
    private static int counter = 1000;

    public static int generateAccountNumber(){
        return ++counter;
    }
}