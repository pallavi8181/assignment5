package assignment5;
import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        System.out.println("Enter password:");
        String pwd=input.nextLine();

        check(pwd);
        input.close();
    }

    static void check(String pwd) {
        boolean upper=false, lower=false, digit=false, special=false;

        for(char ch : pwd.toCharArray()) {
            if(Character.isUpperCase(ch)) upper=true;
            else if(Character.isLowerCase(ch)) lower=true;
            else if(Character.isDigit(ch)) digit=true;
            else special=true;
        }

        if(upper && lower && digit && special && pwd.length()>=8)
            System.out.println("Strong Password");
        else
            System.out.println("Weak Password");
    }
}

