package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_28_Combinations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];
        System.out.println("Enter the numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        showCombinations(numbers);
    }

    public static void showCombinations(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers.length; j++) {
                if (i != j)
                    System.out.println("("+i+", "+j+")");
            }
        }
    }
}
