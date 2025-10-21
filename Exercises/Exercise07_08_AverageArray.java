package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_08_AverageArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] arrayInt = new int[10];
        double[] arrayDouble = new double[10];
        System.out.println("Enter ten double values: ");

        for (int i = 0; i < 10; i++) {
            arrayDouble[i]=input.nextDouble();
        }
        average(arrayInt);
        average(arrayDouble);
        System.out.println("int method: "+average(arrayInt));
        System.out.println("double method: "+average(arrayDouble));
    }
    public static int average(int[] array){
        int sum=0;
        int average=0;
        for (int i = 0 ; i < array.length ; i++){
            sum+=array[i];
        }
        average=sum/array.length;
        return average;
    }
    public static double average(double[] array){
        double sum=0;
        double average=0;
        for (int i = 0 ; i < array.length ; i++){
            sum+=array[i];
        }
        average=sum/array.length;
        return average;
    }
}
