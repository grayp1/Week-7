/*
 * Name: PizzaPlanetOrder.java
 * Written by: Paul Gray
 * Written on: 09/28/2025
 * Purpose: A basic program calculating pizza prices based on size and toppings.
 */



import java.util.Scanner;

public class PizzaPlanetOrder {

    public static void main(String[] args) {

        double finalBill = 0.0;

        char sizeChoice;

        char pepperoniChoice;
        char cheeseChoice;


        Scanner keyboard = new Scanner(System.in);

        
        // --- Getting Pizza Slice ---
        System.out.println("Welcome to Java Pizza Planet!");
        System.out.println("--- Menu ---");
        System.out.println("Small Pizza (S): $15.00");
        System.out.println("Medium Pizza (M): $20.00");
        System.out.println("Large Pizza (L): $25.00");

        System.out.println("Please enter a pizza size (S, M, or L): "); 
        
        sizeChoice = keyboard.next().charAt(0);
        sizeChoice = Character.toLowerCase(sizeChoice);


        // --- Calculating Base Price Based On Size ---
        if(sizeChoice == 's') {
            finalBill = finalBill + 15.00;
            System.out.println("Small Pizza selected: +$15.00");        
        } else if (sizeChoice == 'm') {
            finalBill = finalBill + 20.00;
            System.out.println("Medium Pizza selected: +$20.00");
        } else if (sizeChoice == 'l') {
            finalBill = finalBill + 25.00;
            System.out.println("Large Pizza selected: +$25.00");
        } else {
            System.out.println("Invalid size choice. Defaulting to Small Pizza: +15.00");
            finalBill = finalBill + 15.00;
        }

        // --- Getting Pepperoni Choice ---
        System.out.print("Would you like pepperoni? (y/n): ");

        pepperoniChoice = keyboard.next().charAt(0);
        pepperoniChoice = Character.toLowerCase(pepperoniChoice);


        // --- Calculating Pepperoni Cost --- 
        if(pepperoniChoice == 'y') {
            if(sizeChoice == 's') {
                finalBill = finalBill + 2.00;
                System.out.println("Pepperoni added for Small Pizza: +2.00");
            } else if (sizeChoice == 'm' || sizeChoice == 'l') {
                finalBill = finalBill +3.00;
                System.out.println("Pepperoni added for Medium / Large Pizza: +3.00");
            }
        }


        // --- Getting Extra Cheese Choice ---
        System.out.println("Would you like Extra Cheese? (y/n): ");
        
        cheeseChoice = keyboard.next().charAt(0);
        cheeseChoice = Character.toLowerCase(cheeseChoice);


        // --- Calculating Extra Cheese Cost ---
        if(cheeseChoice == 'y'){
            finalBill = finalBill + 1.00;
            System.out.println("Extra Cheese added for Small Pizza: +1.00");
        }


        // --- Display Final Bill ---
        System.out.println("\n-------------------------------------");
        System.out.printf("Your final bill is: $%.2f\n", finalBill);
        System.out.println("Thank you for ordering from Pizza Planet! Enjoy!");
        System.out.println("---------------------------------------");


        // --- Closing Scanner ---
        keyboard.close();
    }
}