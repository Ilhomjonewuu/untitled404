import java.util.Scanner;

public class pr6 {


    public static boolean isConsecutiveFour(int[] values) {
        int count = 1;

        for (int i = 1; i < values.length; i++) {
            if (values[i] == values[i - 1]) {
                count++;
                if (count == 4) {
                    return true;
                }
            } else {
                count = 1;
            }
        }

        return false;
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of values: ");
        int size = input.nextInt();

        int[] numbers = new int[size];

        System.out.print("Enter the values: ");
        for (int i = 0; i < size; i++) {
            numbers[i] = input.nextInt();
        }

        if (isConsecutiveFour(numbers)) {
            System.out.println("The list has consecutive fours");
        } else {
            System.out.println("The list has no consecutive fours");
        }

        input.close();
    }
}
