import Mypackage.MyClass;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] e = {
            "----------------------------------------",
            "              MENU OPTIONS              ",
            "----------------------------------------",
            "[1] - Temperature Converter",
            "[2] - Even Number Checker",
            "[3] - Inches to Centimeter Converter",
            "[4] - Area of a Rectangle",
            "[5] - Add Range of Numbers",
            "[0] - Exit"
        };

        MyClass.runMenu(sc, e);
        sc.close();
    }
}
