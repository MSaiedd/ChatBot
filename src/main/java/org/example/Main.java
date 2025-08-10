package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        SubCategory overcharges = new SubCategory(
                "Overcharges",
                Arrays.asList("overcharge", "overcharges", "extra fee"),
                "To investigate the overcharges, please provide your account number."
        );
        SubCategory missingPayments = new SubCategory(
                "Missing Payments",
                Arrays.asList("missing payment", "payment not showing"),
                "We are checking your payment history. Please wait a moment."
        );

        // --- Network Issues Subcategories ---
        SubCategory slowConnection = new SubCategory(
                "Slow Connection",
                Arrays.asList("slow", "slow connection", "slow internet"),
                "Please try restarting your router. If the issue persists, let us know."
        );
        SubCategory noConnection = new SubCategory(
                "No Connection",
                Arrays.asList("no connection", "no internet", "can't connect"),
                "We are sorry for the inconvenience. Please check if your device's network cables are properly connected."
        );

        // --- Main Categories ---
        Category billing = new Category(
                "Billing",
                Arrays.asList("billing", "bill", "invoice"),
                Arrays.asList(overcharges,missingPayments),
                "can you provide more info for billing"
        );
        Category network = new Category(
                "Network Issues",
                Arrays.asList("network", "internet", "connection"),
                Arrays.asList(slowConnection, noConnection),
                "can you provide more info for network"
        );

        List<Category> categories = new ArrayList<>();
        categories.add(network);
        categories.add(billing);

        ChatBot chatBot = new ChatBot(categories);
        System.out.println("Welcome To Orange, How Can I Help You");
        System.out.println("To End The Service Just Type Quit or Exit");


        while (true){
            Scanner scanner = new Scanner(System.in);
            String problem = scanner.nextLine();
            if (problem.equalsIgnoreCase("quit")||problem.equalsIgnoreCase("exit"))
                break;
            String response = chatBot.processUserInput(problem);
            System.out.println(response);

        }

    }
}