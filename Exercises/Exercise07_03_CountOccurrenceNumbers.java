package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_03_CountOccurrenceNumbers {
    public static void main(String[] args) {

        int[] numbers = new int[100];

        System.out.println("Enter the integers between 1 and 100: ");
        int[] counts = fillTheArray(numbers);
        displayCounts(counts);
    }
    public static int[] fillTheArray(int[] numbers) {
        Scanner input = new Scanner(System.in);
        int number;

        do {
            number = input.nextInt();
            numbers[number]++;
        }
        while (number != 0);
            return numbers;
    }
    public static void displayCounts(int[] counts) {
        for (int i = 1; i < counts.length; i++) {
            if (counts[i] != 0) {
                if (counts[i] == 1)
                    System.out.println((i) + " occurs " + counts[i] + " time");
                else
                    System.out.println((i) + " occurs " + counts[i] + " times");
            }
        }
    }
}
