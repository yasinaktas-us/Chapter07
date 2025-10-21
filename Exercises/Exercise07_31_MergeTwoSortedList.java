package chapter07.Exercises;

import java.util.Arrays;
import java.util.Scanner;

public class Exercise07_31_MergeTwoSortedList {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter list1");
        int number1 = input.nextInt();
        int[] list1 = new int[number1];
        for (int i = 0; i < list1.length; i++) {
            list1[i] = input.nextInt();
        }

        System.out.println("Enter list1");
        int number2 = input.nextInt();
        int[] list2 = new int[number2];
        for (int i = 0; i < list2.length; i++) {
            list2[i] = input.nextInt();
        }


        System.out.print("The merge list is "+Arrays.toString(merge(list1, list2)));
    }

    public static int[] merge(int[] list1, int[] list2) {
        int[] mergeList = new int[list1.length+ list2.length];
        for (int i = 0; i < list1.length; i++) {
            mergeList[i]=list1[i];
        }
        for (int i = 0; i < list2.length; i++) {
            mergeList[list1.length+i]=list2[i];
        }
        Arrays.sort(mergeList);
        return mergeList;
    }
}
