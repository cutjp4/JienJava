package Mypackage;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MyClass {

    // Temperature Converter
    public static double cToF(double a) {
        // Formula for fahrenheit
        return (a * 1.8) + 32;
    }

    // Even Number Checker
    public static String isEven(int a) {
        // Checks if divisible by 2
        if (a % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }

    // Inches to Centimeter Converter
    public static void iToCm(double a) {
        double b = a * 2.4;
        // Prints directly when called
        System.out.println("Converted value: " + b + " cm");
    }

    // Area of a Rectangle
    public static double rectangleArea(double a, double b) {
        // Returns length * width
        return a * b;
    }

    // Recursive sum from start (a) to end (b)
    public static int addRangeOfNumbers(int a, int b) {
        // Stop once starting number passes the end number
        if (a > b) {
            return 0;
        }
        // Add current number then move to the next one
        return a + addRangeOfNumbers(a + 1, b);
    }

    // Recursive helper for printing menu items cleanly
    public static void printMenu(String[] c, int i) {
        if (i >= c.length) {
            return;
        }
        System.out.println(c[i]);
        printMenu(c, i + 1);
    }

    // Recursive menu loop with try-catch
    public static void runMenu(Scanner sc, String[] e) {
        printMenu(e, 0);
        System.out.print("Enter your Choice: ");

        try {
            int d = sc.nextInt();

            if (d < 0 || d > 5) {
                System.out.println("Invalid choice! Pick a number from 0 to 5.\n");
                runMenu(sc, e);
                return;
            }

            if (d == 0) {
                System.out.println("Exiting program...");
                return;
            }

            switch (d) {
                case 1:
                    System.out.print("Enter temperature in Celsius: ");
                    double cTemp = sc.nextDouble();
                    System.out.println("Fahrenheit: " + cToF(cTemp));
                    break;

                case 2:
                    System.out.print("Enter an integer: ");
                    int numEven = sc.nextInt();
                    System.out.println("The number is " + isEven(numEven));
                    break;

                case 3:
                    System.out.print("Enter measurement in inches: ");
                    double inches = sc.nextDouble();
                    iToCm(inches);
                    break;

                case 4:
                    System.out.print("Enter length: ");
                    double len = sc.nextDouble();
                    System.out.print("Enter width: ");
                    double wid = sc.nextDouble();
                    System.out.println("Area of Rectangle: " + rectangleArea(len, wid));
                    break;

                case 5:
                    System.out.print("Start Num: ");
                    int startNum = sc.nextInt();
                    System.out.print("End Num: ");
                    int endNum = sc.nextInt();
                    int totalSum = addRangeOfNumbers(startNum, endNum);
                    System.out.println("The sum of the number between " + startNum + " and " + endNum + " is: " + totalSum);
                    break;
            }

            System.out.println();
            runMenu(sc, e);

        } catch (InputMismatchException ex) {
            // Clear invalid token so scanner doesn't loop forever
            System.out.println("Invalid input! Please enter a valid number (0-5).\n");
            sc.nextLine();
            runMenu(sc, e);
        }
    }
}

