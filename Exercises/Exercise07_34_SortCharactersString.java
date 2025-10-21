package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_34_SortCharactersString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a string: ");
        String str = input.nextLine();

        System.out.println(sort(str));
    }

    public static String sort(String str) {
        String array = "";
        char[] stringArray = new char[str.length()];
        for (int i = 0; i < stringArray.length; i++) {
            stringArray[i] = str.charAt(i);
        }
        char minChar;
        int minIndex;
        for (int i = 0; i < stringArray.length; i++) {
            minChar = stringArray[i];
            minIndex = i;
            for (int j = i + 1; j < stringArray.length; j++) {
                if (minChar > stringArray[j]) {
                    minChar = stringArray[j];
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                stringArray[minIndex] = stringArray[i];
                stringArray[i] = minChar;
            }
            array += stringArray[i];
        }
        return array;
    }
}
