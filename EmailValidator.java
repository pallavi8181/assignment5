package assignment5;
import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter email:");
        String mail=input.nextLine();
        if(mail.indexOf("@") > 0 && mail.endsWith("@company.com") && !mail.contains(" ")) {
            System.out.println("Valid Email");
        } else {
            System.out.println("Invalid Email");
        }

        input.close();
    }
}
