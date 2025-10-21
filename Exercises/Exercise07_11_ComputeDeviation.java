package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_11_ComputeDeviation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] numbers = new double[10];
        System.out.println("Enter ten numbers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextDouble();
        }

        double mean = mean(numbers);
        double deviation = deviation(numbers, mean);

        System.out.println("The mean is: " + (int)(mean*100)/100.00);
        System.out.println("The deviation is: " + (int)(deviation*100)/100.00);

    }

    public static double mean(double[] numbers) {
        double sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        double mean = sum / numbers.length;
        return mean;
    }

    public static double deviation(double[] numbers, double mean) {
        double sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += Math.pow((numbers[i] - mean), 2);
        }
        double deviation = Math.sqrt((sum / numbers.length - 1));
        return deviation;
    }
}
