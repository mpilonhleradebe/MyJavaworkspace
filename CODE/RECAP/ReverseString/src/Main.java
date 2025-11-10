import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*  Reverse a String
            Problem:
            Given a string, print it reversed.*/

        Scanner sc = new Scanner(System.in);
        try {
            String normal = sc.nextLine();
            for (int i = normal.length()-1;i>=0;i--) {
                System.out.print(normal.charAt(i));
            }
        }

        catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}