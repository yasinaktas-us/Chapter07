package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_09_FindSmallestElement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] numbers = new double[10];
        System.out.println("Enter ten numbers: ");
        for (int i = 0; i < 10; i++) {
            numbers[i]=input.nextDouble();
        }

        System.out.println("The minimum number is: "+min(numbers));
    }
    public static double min(double[] array){
        double min=array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i]<min)
                min=array[i];
        }
        return min;
    }
}
