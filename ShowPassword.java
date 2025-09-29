import java.util.Scanner;
public class ShowPassword {  public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your password: ");
        String password = in.nextLine();
        System.out.println("Your password is: " + password);
    }
}
