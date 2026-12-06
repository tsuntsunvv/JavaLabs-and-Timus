package lr3;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите количество слагаемых: ");
        if (!in.hasNextInt()) {
            System.out.println("Ошибка: нужно ввести целое положительное число.");
            in.close();
            return;
        }
        int count = in.nextInt();
        if (count <= 0) {
            System.out.println("Количество должно быть больше нуля.");
            in.close();
            return;
        }

        long sum = 0;
        int found = 0;
        System.out.println("Цикл for:");
        for (long number = 1; found < count; number++) {
            if (number % 5 == 2 || number % 3 == 1) {
                System.out.print(number + " ");
                sum += number;
                found++;
            }
        }
        System.out.println("\nСумма: " + sum);

        sum = 0;
        found = 0;
        long number = 1;
        System.out.println("Цикл while:");
        while (found < count) {
            if (number % 5 == 2 || number % 3 == 1) {
                System.out.print(number + " ");
                sum += number;
                found++;
            }
            number++;
        }
        System.out.println("\nСумма: " + sum);

        sum = 0;
        found = 0;
        number = 1;
        System.out.println("Цикл do-while:");
        do {
            if (number % 5 == 2 || number % 3 == 1) {
                System.out.print(number + " ");
                sum += number;
                found++;
            }
            number++;
        } while (found < count);
        System.out.println("\nСумма: " + sum);
        in.close();
    }
}
