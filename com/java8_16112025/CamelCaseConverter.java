package com.com.java8_16112025;

import java.util.Scanner;

public class CamelCaseConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter: ");
        String input = sc.nextLine();

        String camelCase = toCamelCase(input);
        System.out.println("CamelCase: " + camelCase);

        sc.close();
    }

    public static String toCamelCase(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        String[] words = input.toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder(words[0]);  // first word stays lowercase

        for (int i = 1; i < words.length; i++) {
            sb.append(Character.toUpperCase(words[i].charAt(0)))
                    .append(words[i].substring(1));
        }

        return sb.toString();
    }
}

