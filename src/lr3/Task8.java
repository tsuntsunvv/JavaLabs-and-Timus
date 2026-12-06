package lr3;

import java.util.Arrays;

public class Task8 {
    public static void main(String[] args) {
        char[] letters = new char[10];
        String vowels = "AEIOUY";
        int index = 0;

        for (char letter = 'A'; letter <= 'Z' && index < letters.length; letter++) {
            if (vowels.indexOf(letter) == -1) {
                letters[index] = letter;
                index++;
            }
        }
        System.out.println("Массив согласных: " + Arrays.toString(letters));
    }
}
