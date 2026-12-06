package lr3;

import java.util.Scanner;


public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите два целых числа: ");
        if (!in.hasNextInt()) {
            System.out.println("Ошибка: первое число должно быть целым.");
            in.close();
            return;
        }
        int a = in.nextInt();
        if (!in.hasNextInt()) {
            System.out.println("Ошибка: второе число должно быть целым.");
            in.close();
            return;
        }
        int b = in.nextInt();
        int min = Math.min(a, b);
        int max = Math.max(a, b);

        System.out.println("Цикл for:");
        for (long number = min; number <= max; number++) {
            System.out.print(number + " ");
        }
        System.out.println();

        long number = min;
        System.out.println("Цикл while:");
        while (number <= max) {
            System.out.print(number + " ");
            number++;
        }
        System.out.println();

        number = min;
        System.out.println("Цикл do-while:");
        do {
            System.out.print(number + " ");
            number++;
        } while (number <= max);
        System.out.println();
        in.close();
    }
}
