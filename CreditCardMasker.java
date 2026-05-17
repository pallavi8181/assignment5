package assignment5;
import java.util.Scanner;

public class CreditCardMasker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter card number:");
        String card = input.nextLine();

        if(card.length() >= 4) {
            String last = card.substring(card.length()-4);
            String result = "****-****-****-" + last;
            System.out.println("Masked: " + result);
        } else {
            System.out.println("Invalid number");
        }

        input.close();
    }
}

