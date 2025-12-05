import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] smallArray = {38, 27, 43, 3, 9, 82, 10};


        System.out.println("Исходный массив: " + Arrays.toString(smallArray));

        MergeSort.sort(smallArray);

        System.out.println("Отсортированный массив: " + Arrays.toString(smallArray));
    }
}