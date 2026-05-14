package Q5;

import java.util.Scanner;

public class MyJavaBurgers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0;

        int choice;

        do {

            // Main Menu
            System.out.println("\n===== MyJava Burgers =====");
            System.out.println("1. Entree");
            System.out.println("2. Side Dish");
            System.out.println("3. Drink");
            System.out.println("4. Exit");

            System.out.print("Select a category: ");
            choice = input.nextInt();

            int item;
            int quantity;
            double price = 0;
            String itemName = "";

            switch (choice) {

                case 1:

                    System.out.println("\n--- Entree Menu ---");
                    System.out.println("1. Tofu Burger - $3.49");
                    System.out.println("2. Cajun Chicken - $4.59");
                    System.out.println("3. Buffalo Wings - $3.99");
                    System.out.println("4. Rainbow Fillet - $2.99");

                    System.out.print("Select item: ");
                    item = input.nextInt();

                    System.out.print("Enter quantity: ");
                    quantity = input.nextInt();

                    switch (item) {

                        case 1:
                            itemName = "Tofu Burger";
                            price = 3.49;
                            break;

                        case 2:
                            itemName = "Cajun Chicken";
                            price = 4.59;
                            break;

                        case 3:
                            itemName = "Buffalo Wings";
                            price = 3.99;
                            break;

                        case 4:
                            itemName = "Rainbow Fillet";
                            price = 2.99;
                            break;

                        default:
                            System.out.println("Invalid item");
                    }

                    total += price * quantity;

                    System.out.println(quantity + " x " + itemName + " added.");
                    break;

                case 2:

                    System.out.println("\n--- Side Dish Menu ---");
                    System.out.println("1. Rice Cracker - $0.79");
                    System.out.println("2. No-Salt Fries - $0.69");
                    System.out.println("3. Zucchini - $1.09");
                    System.out.println("4. Brown Rice - $0.59");

                    System.out.print("Select item: ");
                    item = input.nextInt();

                    System.out.print("Enter quantity: ");
                    quantity = input.nextInt();

                    switch (item) {

                        case 1:
                            itemName = "Rice Cracker";
                            price = 0.79;
                            break;

                        case 2:
                            itemName = "No-Salt Fries";
                            price = 0.69;
                            break;

                        case 3:
                            itemName = "Zucchini";
                            price = 1.09;
                            break;

                        case 4:
                            itemName = "Brown Rice";
                            price = 0.59;
                            break;

                        default:
                            System.out.println("Invalid item");
                    }

                    total += price * quantity;

                    System.out.println(quantity + " x " + itemName + " added.");
                    break;

                case 3:

                    System.out.println("\n--- Drink Menu ---");
                    System.out.println("1. Cafe Mocha - $1.99");
                    System.out.println("2. Cafe Latte - $1.90");
                    System.out.println("3. Espresso - $2.49");
                    System.out.println("4. Oolong Tea - $0.99");

                    System.out.print("Select item: ");
                    item = input.nextInt();

                    System.out.print("Enter quantity: ");
                    quantity = input.nextInt();

                    switch (item) {

                        case 1:
                            itemName = "Cafe Mocha";
                            price = 1.99;
                            break;

                        case 2:
                            itemName = "Cafe Latte";
                            price = 1.90;
                            break;

                        case 3:
                            itemName = "Espresso";
                            price = 2.49;
                            break;

                        case 4:
                            itemName = "Oolong Tea";
                            price = 0.99;
                            break;

                        default:
                            System.out.println("Invalid item");
                    }

                    total += price * quantity;

                    System.out.println(quantity + " x " + itemName + " added.");
                    break;

                case 4:

                    System.out.println("\n===== Order Summary =====");
                    System.out.printf("Total Amount: $%.2f\n", total);
                    System.out.println("Thank you for your order!");
                    break;

                default:
                    System.out.println("Invalid category");

            }

        } while (choice != 4);

        input.close();
    }
}
