import java.util.Scanner;
public class Sumcheck { public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Input first number: ");
        int a = in.nextInt();
        System.out.print("Input second number: ");
        int b = in.nextInt();
        System.out.print("Input third number: ");
        int c = in.nextInt();
        boolean result = (a + b == c);
        System.out.println("The result is " + result);
    }
}