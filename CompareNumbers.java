import java.util.Scanner;
public class CompareNumbers {
    public static void main(String[] args) { Scanner in = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = in.nextInt();
        System.out.print("Enter second number: ");
        int b = in.nextInt();
        if (a > b) System.out.println(a + " is greater");
        else if (a < b) System.out.println(b + " is greater");
        else System.out.println("Both numbers are equal");
    }
}