package lr4;

import java.util.Random;
public class Task5 {
    public static void main(String[] args) {
        int rows = 3;
        int columns = 5;
        int[][] original = new int[rows][columns];
        int[][] transposed = new int[columns][rows];

        Random random = new Random();

        System.out.println("Исходный массив:");
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                original[row][column] = random.nextInt(10);
                System.out.print(original[row][column] + " ");
            }
            System.out.println();
        }

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                transposed[column][row] = original[row][column];
            }
        }

        System.out.println("Массив после перестановки строк и столбцов:");
        for (int row = 0; row < columns; row++) {
            for (int column = 0; column < rows; column++) {
                System.out.print(transposed[row][column] + " ");
            }
            System.out.println();
        }
    }
}


