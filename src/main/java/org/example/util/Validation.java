package org.example.util;

public class Validation {

    public static boolean isValidAmount(double amount) {

        return amount > 0;

    }

    public static boolean isValidAccountNumber(String accountNumber) {

        return accountNumber != null &&
                accountNumber.length() >= 9;

    }

}