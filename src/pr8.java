import java.util.Scanner;

public class pr8 {


    public static int countVowels(String s) {
        int count = 0;
        s = s.toLowerCase();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                        ch == 'o' || ch == 'u') {
                    count++;
                }
            }
        }

        return count;
    }


    public static int countConsonants(String s) {
        int count = 0;
        s = s.toLowerCase();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isLetter(ch)) {
                if (!(ch == 'a' || ch == 'e' || ch == 'i' ||
                        ch == 'o' || ch == 'u')) {
                    count++;
                }
            }
        }

        return count;
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String userInput = input.nextLine();

        int vowels = countVowels(userInput);
        int consonants = countConsonants(userInput);

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

        input.close();
    }
}
