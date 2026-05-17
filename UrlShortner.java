package assignment5;
import java.util.Scanner;

public class UrlShortner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter title:");
        String text=input.nextLine();
        String slug=text.trim().toLowerCase().replaceAll("[^a-z0-9 ]","").replaceAll("\\s+","-");
        System.out.println("URL: " + slug);
        input.close();
    }
}
