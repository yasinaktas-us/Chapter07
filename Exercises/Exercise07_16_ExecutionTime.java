package chapter07.Exercises;

public class Exercise07_16_ExecutionTime {
    public static void main(String[] args) {
        int[] array = new int[100000];

        for (int i=0;i<array.length;i++){
            array[i]=(int)(Math.random()*100000);
        }
        int key=(int)(Math.random()*100000);

        long start = System.currentTimeMillis();
        linearSearch(array,key);
        long finish = System.currentTimeMillis();

        long executionTime = finish-start;
        System.out.println("Execution time of linear search is : "+executionTime+ " ms");
    }
    public static int linearSearch(int[] array, int key){
        for (int i = 0; i < array.length; i++) {
            if(key == array[i])
                return i;
        }
        return -1;
    }
}
