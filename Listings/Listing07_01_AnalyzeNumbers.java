package chapter07.Listings;

import java.util.Scanner;

public class Listing07_01_AnalyzeNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of items: ");
        int items = input.nextInt();

        double[] numbers = new double[items];
        double sum = 0;

        System.out.println("Enter the numbers: ");
        for (int i = 0; i < items; i++) {
            numbers[i]=input.nextDouble();
            sum+=numbers[i];
        }
        double average = sum /items;

        //num of above the average calc
        int count = 0;
        for (int i = 0; i < items; i++) {
            if(numbers[i]>average)
                count++;
        }
        System.out.println("Average is : "+average);
        System.out.println("Above the average is "+count);
    }
}
