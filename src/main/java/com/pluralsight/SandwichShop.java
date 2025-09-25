package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner sandwichScanner = new Scanner(System.in);
        System.out.println("Please enter which of the following sandwiches you would like (1 or 2):");
        System.out.println("1. Regular: base price $5.45");
        System.out.println("2. Large: base price $8.95");
        char sandwichSelection = sandwichScanner.next().charAt(0);
        System.out.println("Would you like your sandwich loaded? (yes/no)");
        String sandwichLoaded = sandwichScanner.next();
        System.out.println("Please enter your age:");
        int ageProvided = sandwichScanner.nextInt();
        float priceModifier;
        float basePrice = 0;
        String sandwichName = null;

        if (sandwichSelection == '1') {
            basePrice = 5.45F;
            sandwichName = "regular";
        }
        else if (sandwichSelection == '2') {
            basePrice = 8.95F;
            sandwichName = "large";
        }
        else {
            System.out.println("Invalid selection");
        }

        float loadedCost = 0;

        if (sandwichLoaded.equalsIgnoreCase("yes")) {
            if (sandwichSelection == '1') {
                loadedCost = 1F;
            }
            else if (sandwichSelection == '2') {
                loadedCost = 1.75F;
            }
        }


        if (ageProvided <= 17) {
            priceModifier = 0.9F;
        }
        else if (ageProvided >= 65) {
            priceModifier = 0.8F;
        }
        else {
            priceModifier = 1.0F;
        }

        float totalPrice = priceModifier * (basePrice + loadedCost);

        System.out.printf("Your total price for a " + sandwichName + " sandwich is $%.2f", totalPrice);

    }
}
