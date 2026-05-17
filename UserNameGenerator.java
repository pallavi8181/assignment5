package assignment5;
import java.util.Scanner;

public class UserNameGenerator {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        System.out.println("Enter Full Name:");
        String name=input.nextLine().trim();
        String[] arr=name.split("\\s+");
        String user;
        if(arr.length > 1)
            user=arr[0].toLowerCase() + "." + arr[arr.length-1].toLowerCase();
        else
            user=arr[0].toLowerCase();
        System.out.println("Username: " + user);
        input.close();
    }
}
