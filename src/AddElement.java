import java.util.Arrays;
import java.util.Scanner;

public class AddElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] arr = {10, 4, 6, 7, 8, 0, 4, 6, 0, 0};
        System.out.print("Original array: ");

        for (int j : arr) {
            System.out.printf("%-4d", j);
        }
        System.out.println();

        System.out.print("Original index: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%-4d", i);
        }

        System.out.println();
        System.out.print("Value want to add: ");
        int value = scanner.nextInt();

        boolean check = false;

        int index;

        do {
            System.out.print("At index: ");
            index = scanner.nextInt();
            if (index <= -1 || index >= arr.length) {
                System.out.println("Invalid index, please choose again!");
            } else {
                check = true;
            }
        } while (!check);

        for (int i = arr.length - 1; i > index; i--) {
            arr[i] = arr[i - 1];
        }

        arr[index] = value;

        System.out.print("New array: ");

        for (int j : arr) {
            System.out.printf("%-4d", j);
        }
        System.out.println();

        System.out.print("New index: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%-4d", i);
        }

    }
}
