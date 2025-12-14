package com.vistaCardNetwork.visacardnetwork.util;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class CardNumberGenerator {

    public String generateCardNumber(String networkPrefix, String bankCode) {

        String bankPrefix = bankCode.substring(0, 4);
        String randomSixDigits = String.format("%06d", new Random().nextInt(999999));

        String partial = networkPrefix + bankPrefix + randomSixDigits;

        int checksum = calculateLuhnChecksum(partial);

        return partial + checksum;
    }

    private int calculateLuhnChecksum(String number) {
        int sum = 0;
        boolean alternate = true;

        for (int i = number.length() - 1; i >= 0; i--) {
            int n = Character.getNumericValue(number.charAt(i));
            if (alternate) {
                n *= 2;
                if (n > 9) n -= 9;
            }
            sum += n;
            alternate = !alternate;
        }
        return (10 - (sum % 10)) % 10;
    }
}
