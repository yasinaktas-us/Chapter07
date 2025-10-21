package chapter07.Exercises;

import java.util.Arrays;
import java.util.Scanner;

public class Exercise07_27_IdenticalArrays {
    public static void main(String[] args) {

        System.out.println("Enter list1: ");
        int[] list1 = fillTheList();

        System.out.println("Enter list2: ");
        int[] list2 = fillTheList();

        boolean isEquals = equals(list1, list2);
        if (isEquals)
            System.out.println("Two lists are identical");
        else
            System.out.println("Two lists are not identical");

    }

    public static int[] fillTheList() {
        Scanner input = new Scanner(System.in);
        int[] list = new int[input.nextInt()];
        for (int i = 0; i < list.length; i++) {
            list[i] = input.nextInt();
        }
        return list;
    }

    public static boolean equals(int[] list1, int[] list2) {
        int countsList1[] = countNumbers(list1);
        int countsList2[] = countNumbers(list2);
        if (Arrays.equals(countsList1,countsList2))
            return true;
        else
            return false;
    }
    public static int[] countNumbers(int[] list){
        int[] count = new int[10];
        for (int i =0;i<list.length;i++){
            count[list[i]]++;
        }
        return count;
    }
}
