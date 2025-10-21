package chapter07.Exercises;

public class Exercise07_10_FindIndexSmallestElement {
    public static void main(String[] args) {
        double[] numbers = {50, 26, 31, 45, 12, 5, 14, 11, 9, 8.9};

        indexOfSmallestElement(numbers);
        System.out.println("The index of the smallest element: ["+indexOfSmallestElement(numbers)+"]");
    }

    public static int indexOfSmallestElement(double[] array) {
        double min=array[0];    //first index value
        int minIndex=0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
                minIndex = i;
            }
        }
            return minIndex;
    }
}
