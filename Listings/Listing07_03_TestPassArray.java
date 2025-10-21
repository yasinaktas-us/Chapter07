package chapter07.Listings;

public class Listing07_03_TestPassArray {
    public static void main(String[] args) {

        int[] a = {1, 4};

        System.out.println("Before invoking swap method");
        System.out.println("a[0]:" + a[0] + " a[1]:" + a[1]);
        swap(a[0], a[1]);
        System.out.println("After invoking swap method");
        System.out.println("a[0]:" + a[0] + " a[1]:" + a[1]);


        System.out.println("Before invoking swapArrayItems method");
        System.out.println("a[0]:" + a[0] + " a[1]:" + a[1]);
        swapArrayItems(a);
        System.out.println("After invoking swapArrayItems method");
        System.out.println("a[0]:" + a[0] + " a[1]:" + a[1]);

    }

    public static void swap(int num1, int num2) {
        int temp = num1;
        num1 = num2;
        num2 = temp;
    }

    public static void swapArrayItems(int[] a) {
        int temp = a[0];
        a[0] = a[1];
        a[1] = temp;
    }
}
