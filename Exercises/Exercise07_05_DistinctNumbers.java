package chapter07.Exercises;

import java.util.Arrays;
import java.util.Scanner;

public class Exercise07_05_DistinctNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];
        System.out.println("Enter ten numbers: ");

        for (int i = 0; i < 10; i++) {
            numbers[i] = input.nextInt();
        }

        System.out.println("The number of distinct number "+ distinctNumbers(numbers).length);
        System.out.println("The distinct numbers are: "+ Arrays.toString(distinctNumbers(numbers)));

    }
    public static int[] distinctNumbers(int[] list){
        int[] distinct = new int[list.length];
        int count = 0;
        for (int i = 0; i < list.length; i++) {
            if(linearSearch(distinct,list[i])==-1) {
                distinct[count] = list[i];
                count++;
            }
        }
        int[] newArray = new int[count];
        for (int i =0; i<newArray.length;i++){
            newArray[i]= distinct[i];
        }
        return newArray;
    }
    public static int linearSearch(int[] array, int key){
        for (int i = 0; i < array.length; i++) {
            if(key == array[i])
                return i;
        }
        return -1;
    }

}
