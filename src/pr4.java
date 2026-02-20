import java.util.Scanner;

public class pr4 {


    public static int indexOfSmallestElement(double[] array) {

        if (array == null || array.length == 0) {
            return -1;
        }

        int smallestIndex = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[smallestIndex]) {
                smallestIndex = i;
            }
        }

        return smallestIndex;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double[] numbers = new double[10];

        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextDouble();
        }

        int index = indexOfSmallestElement(numbers);

        System.out.println("The index of the smallest element is: " + index);

        input.close();
    }
}

