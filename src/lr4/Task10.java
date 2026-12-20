package lr4;

import java.util.Scanner;
public class Task10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String alphabet = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";

        System.out.println("Введите текст для шифрования");
        String text = in.nextLine();

        System.out.println("Введите ключ");
        int key = in.nextInt() % alphabet.length();

        String encrypted = shiftText(text, key, alphabet);
        System.out.println("Текст после преобразования: " + encrypted);

        System.out.println("Выполнить обратное преобразование? (y/n)");
        String answer = in.next();

        if (answer.equals("y")) {
            System.out.println("Исходный текст: " + shiftText(encrypted, -key, alphabet));
        } else if (answer.equals("n")) {
            System.out.println("До свидания!");
        } else {
            System.out.println("Введите корректный ответ");
        }

        in.close();
    }

    public static String shiftText(String text, int shift, String alphabet) {
        char[] characters = text.toCharArray();

        for (int i = 0; i < characters.length; i++) {
            int index = alphabet.indexOf(characters[i]);

            if (index >= 0) {
                int newIndex = Math.floorMod(index + shift, alphabet.length());
                characters[i] = alphabet.charAt(newIndex);
            }
        }

        return new String(characters);
    }
}


