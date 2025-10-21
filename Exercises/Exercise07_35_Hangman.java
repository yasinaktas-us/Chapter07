package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_35_Hangman {
    public static void main(String[] args) {
        String[] words = {"program", "write", "yasin", "inaracademy"};

        guessWord(words);
    }

    public static void guessWord(String[] words) {
        Scanner input = new Scanner(System.in);
        String str = words[(int) (Math.random() * (words.length))];

        char[] word = getChars(str);
        char[] guessWord = charsWithStars(word);
        int missedCount = 0;
        do {
            missedCount = getMissedCount(input, word, guessWord, missedCount);
        }
        while (!checkWord(guessWord, word));

        System.out.print("The word is " + "'" + str + "'" + ". ");
        if (missedCount > 1)
            System.out.println("You missed " + missedCount + " time. ");
        else
            System.out.println("You missed " + missedCount + " times. ");

        System.out.println("Do you want to guess another word? Enter y or n");
        char isContinue = input.next().charAt(0);
        if (isContinue == 'y')
            guessWord(words);
        else
            System.exit(0);
    }

    private static int getMissedCount(Scanner input, char[] word, char[] guessWord, int missedCount) {
        int correctletter = 0;
        char guess = makeGuess(input, guessWord);
        for (int i = 0; i < word.length; i++) {
            if (guess == word[i]) {
                guessWord[i] = guess;
                correctletter++;
            }
        }
        if (correctletter == 0) {
            System.out.println(guess + " is not in the word");
            missedCount++;
        }
        return missedCount;
    }

    private static char makeGuess(Scanner input, char[] guessWord) {
        System.out.print("(Guess) Enter a letter in word ");
        for (int i = 0; i < guessWord.length; i++) {
            System.out.print(guessWord[i]);
        }
        System.out.print(" > ");
        char guess = input.next().charAt(0);
        return guess;
    }

    private static char[] charsWithStars(char[] word) {
        char[] guessWord = new char[word.length];
        for (int i = 0; i < guessWord.length; i++) {
            if (guessWord[i] == '\u0000') {
                guessWord[i] = '*';
            }
        }
        return guessWord;
    }

    public static char[] getChars(String str) {
        char[] word = new char[str.length()];
        for (int i = 0; i < word.length; i++) {
            word[i] = str.charAt(i);
        }
        return word;
    }

    public static boolean checkWord(char[] guessWord, char[] word) {
        for (int i = 0; i < word.length; i++) {
            if (guessWord[i] != word[i]) {
                return false;
            }
        }
        return true;
    }
}
