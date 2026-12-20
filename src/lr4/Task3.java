package lr4;

public class Task3 {
    public static void main(String[] args) {

        int height = 4;
        int width = 9;
        int[][] rectangle = new int[height][width];

        for (int row = 0; row < height; row++) {
            for (int column = 0; column < width; column++) {
                rectangle[row][column] = 2;
            }
        }

        for (int row = 0; row < height; row++) {
            for (int column = 0; column < width; column++) {
                System.out.print(rectangle[row][column]);
            }
            System.out.println();
        }
    }
}


