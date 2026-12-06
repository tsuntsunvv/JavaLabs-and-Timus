package lr3;

import java.util.Arrays;
import java.util.Scanner;


public class Task6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        if (!in.hasNextInt()) {
            System.out.println("Ошибка: размер массива должен быть целым числом.");
            in.close();
            return;
        }
        int size = in.nextInt();
        if (size <= 0) {
            System.out.println("Ошибка: размер массива должен быть больше нуля.");
            in.close();
            return;
        }

        long[] numbers = new long[size];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = 2L + 5L * i;
        }
        System.out.println("Массив: " + Arrays.toString(numbers));
        in.close();
    }
}
