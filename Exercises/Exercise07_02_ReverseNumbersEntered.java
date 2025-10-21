package chapter07.Exercises;

public class Exercise07_02_ReverseNumbersEntered {
    public static void main(String[] args) {
        int[] array = {3, 6, 9, 45, 12, 9, 27, 13, 21, 100};
        reverseNumbers(array);
    }
    public static void reverseNumbers(int[] array){
        int[] reverse=new int[array.length];
        for (int i = 0; i < array.length; i++) {
            reverse[(reverse.length)-i-1]=array[i];
        }
        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i]+" ");
        }
    }
}
