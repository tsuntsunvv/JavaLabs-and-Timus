package lr4;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите высоту треугольника: ");
        int height = in.nextInt();

        for (int row = 1; row <= height; row++) {
            for (int column = 1; column <= row; column++) {
                System.out.print("*");
            }
            System.out.println();
        }

        in.close();
    }
}

