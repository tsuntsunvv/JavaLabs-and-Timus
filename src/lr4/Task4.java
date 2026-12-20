package lr4;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите высоту треугольника: ");
        int height = in.nextInt();
        char[][] triangle = new char[height][height];

        for (int row = 0; row < height; row++) {
            for (int column = 0; column <= row; column++) {
                triangle[row][column] = '*';
            }
        }

        for (int row = 0; row < height; row++) {
            for (int column = 0; column <= row; column++) {
                System.out.print(triangle[row][column]);
            }
            System.out.println();
        }

        in.close();
    }
}

