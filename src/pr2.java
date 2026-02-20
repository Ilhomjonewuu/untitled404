import java.util.Scanner;

public class pr2 {

    public static int count(String str, char a) {
        int counter = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == a) {
                counter++;
            }
        }
        return counter;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = input.nextLine();

        System.out.print("Enter a character: ");
        char ch = input.next().charAt(0);

        int result = count(str, ch);

        System.out.println("The number of occurrences of '" + ch + "' is: " + result);

        input.close();
    }
}
