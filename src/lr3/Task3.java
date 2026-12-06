package lr3;

import java.util.Scanner;


public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите количество чисел Фибоначчи от 1 до 92: ");
        if (!in.hasNextInt()) {
            System.out.println("Ошибка: нужно ввести целое положительное число.");
            in.close();
            return;
        }
        int count = in.nextInt();
        if (count < 1 || count > 92) {
            System.out.println("Введите число от 1 до 92.");
            in.close();
            return;
        }

        long a = 1;
        long b = 0;
        System.out.println("Цикл for:");
        for (int i = 0; i < count; i++) {
            long next = a + b;
            a = b;
            b = next;
            System.out.print(b + " ");
        }
        System.out.println();

        a = 1;
        b = 0;
        int i = 0;
        System.out.println("Цикл while:");
        while (i < count) {
            long next = a + b;
            a = b;
            b = next;
            System.out.print(b + " ");
            i++;
        }
        System.out.println();

        a = 1;
        b = 0;
        i = 0;
        System.out.println("Цикл do-while:");
        do {
            long next = a + b;
            a = b;
            b = next;
            System.out.print(b + " ");
            i++;
        } while (i < count);
        System.out.println();
        in.close();
    }
}
