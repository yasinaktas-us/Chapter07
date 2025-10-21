package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_30_ConsecutiveFours {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of values: ");
        int numbers = input.nextInt();

        int[] values = new int[numbers];
        System.out.println("Enter the values:");
        for (int i = 0; i < values.length; i++) {
            values[i]=input.nextInt();
        }

        if (isConsecutive(values))
            System.out.println("The list has consecutive fours!");
        else
            System.out.println("The list has no consecutive fours!");

    }
    public static boolean isConsecutive(int[] array) {
        int count = 0;
        int temp = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] == temp)
                count++;
            temp = array[i];
        }
        if (count >= 3)
            return true;
        else
            return false;
    }
}
