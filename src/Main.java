import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int array[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        System.out.println(Arrays.toString(array));

        System.out.print("Enter a number to add in the array: ");
        int input = scanner.nextInt();
        System.out.print("Enter a position to add in the array: ");
        int position = scanner.nextInt();

        if (position <= -1 || position >= array.length - 1) {
            System.out.print("Can't add element in this position");
            scanner.close();
            return;
        }

        int newArray[] = new int[array.length + 1];
        for (int i = 0; i < array.length; i++) {
            if (i < position) {
                newArray[i] = array[i];
            } else {
                newArray[i + 1] = array[i];
            }
        }
        newArray[position] = input;
        System.out.print(Arrays.toString(newArray));

        scanner.close();
    }
}
