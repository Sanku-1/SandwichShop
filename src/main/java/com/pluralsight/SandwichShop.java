package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner sandwichScanner = new Scanner(System.in);
        System.out.println("Please enter which of the following sandwiches you would like (1 or 2):");
        System.out.println("1. Regular: base price $5.45");
        System.out.println("2. Large: base price $8.95");
        char sandwichSelection = sandwichScanner.next().charAt(0);
        System.out.println("Please enter your age:");
        int ageProvided = sandwichScanner.nextInt();
        float priceModifier;
        if (ageProvided <= 17) {
            priceModifier = 0.9F;
        }
        else if (ageProvided >= 65) {
            priceModifier = 0.8F;
        }
        else {
            priceModifier = 1.0F;
        }

    }
}
