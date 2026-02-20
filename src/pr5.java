import java.util.Arrays;
import java.util.Scanner;

public class pr5 {


    public static String sort(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String userInput = input.nextLine();

        String sortedString = sort(userInput);

        System.out.println("Sorted string: " + sortedString);

        input.close();
    }
}
