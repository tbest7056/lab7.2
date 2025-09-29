import java.util.Scanner;
public class PatternSum { public static void main(String[] args) { Scanner in = new Scanner(System.in);
        System.out.print("Input number: ");
        int n = in.nextInt();
        int nn = n * 10 + n;
        int nnn = n * 100 + nn;
        int result = n + nn + nnn;
        System.out.println(n + " + " + nn + " + " + nnn + " = " + result);
    }
}