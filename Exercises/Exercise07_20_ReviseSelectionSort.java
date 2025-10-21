package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_20_ReviseSelectionSort {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[4];

        System.out.println("Enter ten numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i]=input.nextInt();
        }
        selectionSort(numbers);
    }
    public static void selectionSort(int[] numbers) {
        int maxValue;
        int maxIndex;
        for (int i = numbers.length-1; i >= 0; i--) {
            maxValue = numbers[i];
            maxIndex = i;
            for (int j = i-1; j >=0 ; j--) {
                if (maxValue < numbers[j]) {
                    maxValue = numbers[j];
                    maxIndex = j;
                }
            }
            // if maxIndex changed
            if (maxIndex != i) {
                numbers[maxIndex]=numbers[i];
                numbers[i] = maxValue;
            }
        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}
