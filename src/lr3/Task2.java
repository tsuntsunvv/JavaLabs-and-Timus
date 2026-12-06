package lr3;

import java.util.Locale;
import java.util.Scanner;


public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите название дня недели: ");
        String day = in.nextLine().trim().toLowerCase(Locale.ROOT);
        switch (day) {
            case "понедельник":
                System.out.println("Номер дня: 1");
                break;
            case "вторник":
                System.out.println("Номер дня: 2");
                break;
            case "среда":
                System.out.println("Номер дня: 3");
                break;
            case "четверг":
                System.out.println("Номер дня: 4");
                break;
            case "пятница":
                System.out.println("Номер дня: 5");
                break;
            case "суббота":
                System.out.println("Номер дня: 6");
                break;
            case "воскресенье":
                System.out.println("Номер дня: 7");
                break;
            default:
                System.out.println("Такого дня нет.");
        }
        in.close();
    }
}
