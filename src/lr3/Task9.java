package lr3;

import java.util.Arrays;
import java.util.Random;

public class Task9 {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(10);
        }
        System.out.println("Массив: " + Arrays.toString(numbers));

        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        System.out.println("Минимальное значение: " + min);
        System.out.print("Индексы минимальных элементов (с нуля): ");
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == min) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
