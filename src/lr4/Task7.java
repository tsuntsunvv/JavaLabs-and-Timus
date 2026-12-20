package lr4;

public class Task7 {
    public static void main(String[] args) {
        int rows = 3;
        int columns = 5;
        int[][] array = new int[rows][columns];
        int number = 1;

        for (int row = 0; row < rows; row++) {
            if (row % 2 == 0) {
                for (int column = 0; column < columns; column++) {
                    array[row][column] = number;
                    number++;
                }
            } else {
                for (int column = columns - 1; column >= 0; column--) {
                    array[row][column] = number;
                    number++;
                }
            }
        }

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                System.out.printf("%3d", array[row][column]);
            }
            System.out.println();
        }
    }
}


