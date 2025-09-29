import java.util.Scanner;
public class Check { public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first double: ");
        double a = in.nextDouble();
        System.out.print("Enter second double: ");
        double b = in.nextDouble();
        boolean result = (a > 0 && a < 1) && (b > 0 && b < 1);
        System.out.println("Result: " + result);
    }
}