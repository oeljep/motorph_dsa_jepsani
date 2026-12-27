package src.excercises;

import java.util.LinkedList;
import java.util.Scanner;

public class Queue {

    // Exercise: Simulating a Customer Service Queue
    public static void main(String[] args) {
        java.util.Queue<String> customerQueue = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        String input;

        System.out.println("===== Customer Service Queue =====");
        System.out.println(
                "1. Add Customer \n 2. Serve Next Customer \n 3. View Next Customer \n 4. Display Waiting Line \n 5. Exit");

        while (true) {
            System.out.print("Enter your choice: ");
            input = scanner.nextLine();

            if (input.equalsIgnoreCase("1")) {
                System.out.print("Enter customer name: ");
                String customerName = scanner.nextLine();
                customerQueue.add(customerName);
                System.out.println(customerName + " has been added to the queue.");
            } else if (input.equalsIgnoreCase("2")) {
                if (!customerQueue.isEmpty()) {
                    String customer = customerQueue.poll();
                    System.out.println("Serving customer: " + customer);
                } else {
                    System.out.println("No customers in the queue.");
                }
            } else if (input.equalsIgnoreCase("3")) {
                if (!customerQueue.isEmpty()) {
                    String nextCustomer = customerQueue.peek();
                    System.out.println("Next customer in line: " + nextCustomer);
                } else {
                    System.out.println("No customers in the queue.");
                }
            } else if (input.equalsIgnoreCase("4")) {
                if (!customerQueue.isEmpty()) {
                    System.out.println("Waiting line:");
                    for (String customer : customerQueue) {
                        System.out.println("- " + customer);
                    }
                } else {
                    System.out.println("No customers in the queue.");
                }
            } else if (input.equalsIgnoreCase("5")) {
                System.out.println("Thank you for using the Customer Service Queue. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
