package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_14_ComputingGCD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Enter five numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }
        System.out.println("GCD is " + gcd(numbers));
    }

    public static int gcd(int... numbers) {
        int gcd = 1;
        int min = getMin(numbers);

        int count = 0;
        for (int i = 2; i <= min; i++) {
            for (int j = 0; j <= numbers.length; i++) {
                if (numbers[j] % i == 0) {
                    count++;
                    if (count == numbers.length - 1)
                        gcd = i;
                } else {
                    count = 0;
                }
            }
        }
        return gcd;
    }

    public static int getMin(int[] array) {
        int min = array[0];
        for (int i = 0; i < array.length; i++) {
            if (min > array[i]) {
                min = array[i];
            }
        }
        return min;
    }
}
