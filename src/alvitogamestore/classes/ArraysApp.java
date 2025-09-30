package alvitogamestore.classes;

import java.util.Arrays;

public class ArraysApp {
    public static void main(String[] args) {
        int[] numbers = {
                22, 25, 55, 56, 30, 36, 18, 9, 2, 6, 43
        };

        Arrays.sort(numbers);

        System.out.println(Arrays.toString(numbers));

        System.out.println(Arrays.binarySearch(numbers, 7));
        System.out.println(Arrays.binarySearch(numbers, 55));

        int[] numberCopies = Arrays.copyOf(numbers, 5);
        System.out.println(Arrays.toString(numberCopies));

        int[] numberCopies2 = Arrays.copyOfRange(numbers, 6, 10);
        System.out.println(Arrays.toString(numberCopies2));

        System.out.println(Arrays.equals(numberCopies, numberCopies2));
    }
}
