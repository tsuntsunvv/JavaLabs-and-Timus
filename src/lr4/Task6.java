package lr4;

import java.util.Random;
public class Task6 {
    public static void main(String[] args) {
        int[][] original = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        int rows = original.length;
        int columns = original[0].length;

        Random random = new Random();
        int removedRow = random.nextInt(rows);
        int removedColumn = random.nextInt(columns);

        int[][] result = new int[rows - 1][columns - 1];

        int newRow = 0;
        for (int row = 0; row < rows; row++) {
            if (row == removedRow) {
                continue;
            }

            int newColumn = 0;
            for (int column = 0; column < columns; column++) {
                if (column == removedColumn) {
                    continue;
                }

                result[newRow][newColumn] = original[row][column];
                newColumn++;
            }
            newRow++;
        }

        System.out.println("Индекс удалённой строки: " + removedRow);
        System.out.println("Индекс удалённого столбца: " + removedColumn);
        System.out.println("Новый массив:");

        for (int row = 0; row < result.length; row++) {
            for (int column = 0; column < result[row].length; column++) {
                System.out.print(result[row][column] + " ");
            }
            System.out.println();
        }
    }
}

