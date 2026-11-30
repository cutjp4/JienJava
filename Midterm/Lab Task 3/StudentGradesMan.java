import java.util.Scanner;

public class StudentGradesMan {
    // Displays the student's basic information
    public static void studInfo(String idn, String sd, String course, String yl) {
        System.out.println("Student Details: " + idn + " " + course + " " + yl);
        System.out.println("Full Name: " + sd);
    }

    // Computes and returns the average of the three grades
    public static double getAverage(double n1, double n2, double n3) {
        double sum = n1 + n2 + n3;
        double ave = sum / 3;
        return ave;
    }

    // Prints either the letter or numeric grade equivalent based on user choice (L or N)
    public static void getEquiv(double ave, char choice) {
        switch (choice) {
            case 'L':
            case 'l': {
                System.out.printf("%-20s: ", "Letter Grade is");
                // Checks which letter grade bracket the average falls into
                if (ave >= 90 && ave <= 100) {
                    System.out.print("A");
                } else if (ave >= 83 && ave <= 89) {
                    System.out.print("B");
                } else if (ave >= 75 && ave <= 82) {
                    System.out.print("C");
                } else if (ave >= 60 && ave <= 74) {
                    System.out.print("D");
                } else {
                    System.out.print("F");
                }
                break; // Exit switch after printing
            }

            case 'N':
            case 'n': {
                System.out.printf("%-20s: ", "Numerical Grade is");
                // Matches the average to the numerical grade scale
                if (ave >= 96 && ave <= 100) {
                    System.out.print("4.00");
                } else if (ave >= 90 && ave <= 95) {
                    System.out.print("3.50");
                } else if (ave >= 84 && ave <= 89) {
                    System.out.print("3.00");
                } else if (ave >= 77 && ave <= 83) {
                    System.out.print("2.50");
                } else if (ave >= 70 && ave <= 76) {
                    System.out.print("2.00");
                } else {
                    System.out.print("1.00");
                }
                break;
            }

            default: {
                // Handles invalid inputs other than L or N
                System.out.println("No Match!");
                break;
            }
        }
    }

    // Returns PASSED if the average is at least 75, otherwise FAILED
    public static String getRemarks(double ave) {
        if (ave >= 75) {
            return "PASSED";
        } else {
            return "FAILED";
        }
    }

    // Prints the formatted average and remarks together
    public static void displayResult(double ave) {
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-20s: %.2f%n", "Average is", ave);
        System.out.printf("%-20s: ", "Remarks");
        System.out.print(getRemarks(ave));
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("--------------------------------------------------------");
        Scanner sc = new Scanner(System.in);

        // Gather student details first
        System.out.printf("%-20s: ", "Student ID");
        String idn = sc.nextLine();

        System.out.printf("%-20s: ", "Student Name");
        String sdn = sc.nextLine();

        System.out.printf("%-20s: ", "Course");
        String course = sc.nextLine();

        System.out.printf("%-20s: ", "Year Level");
        String yl = sc.nextLine();

        System.out.println("--------------------------------------------------------");

        // Read the three subject grades
        System.out.printf("%-20s: ", "Enter Grade 1: ");
        double n1 = sc.nextDouble();
        System.out.printf("%-20s: ", "Enter Grade 2: ");
        double n2 = sc.nextDouble();
        System.out.printf("%-20s: ", "Enter Grade 3: ");
        double n3 = sc.nextDouble();

        System.out.println("--------------------------------------------------------");
        // Ask the user whether to display a letter or numeric grade
        System.out.print("Display Letter Grade or Numeric Grade [L|N]: ");
        char choice = sc.next().charAt(0);
        System.out.println();

        System.out.println("--------------------------------------------------------");
        // Call all the methods to display the final output
        studInfo(idn, sdn, course, yl);
        double average = getAverage(n1, n2, n3);
        displayResult(average);
        getEquiv(average, choice);

        sc.close();
    }
}
