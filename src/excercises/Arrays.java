package src.excercises;

import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        int[] myArray = { 25, 4, 16, 9, 10 };
        int sum = 0;

        // Exercise 1: Calculate the sum of the elements in the array
        for (int i = 0; i < myArray.length; i++) {
            sum += myArray[i];
        }
        System.out.println("The sum of the array elements is: " + sum);

        // Exercise 2: Find the specific value in the array
        boolean found = false;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to search: ");
        int target = scanner.nextInt();

        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == target) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("The number " + target + " was found in the array.");
        } else {
            System.out.println("The number " + target + " was not found in the array.");
        }

        // Exercise 3: Calculating the sum of entered values in array
        int[] userArray = new int[5];
        for (int i = 0; i < userArray.length; i++) {
            System.out.print("Enter a number for index " + i + ": ");
            userArray[i] = scanner.nextInt();
        }

        int userSum = 0;
        for (int i = 0; i < userArray.length; i++) {
            userSum += userArray[i];
        }
        System.out.println("The sum of the user-entered array elements is: " + userSum);

        scanner.close();
    }
}
