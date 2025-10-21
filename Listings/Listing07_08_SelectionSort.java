package chapter07.Listings;

public class Listing07_08_SelectionSort {
    public static void main(String[] args) {
        double[] list = {1,4,3.5,7.4,6,8,7};
        selectionSort(list);
    }
    public static void selectionSort(double[] list){
        for (int i = 0; i < list.length; i++) {
            double minValue = list[i];
            int minIndex=i;
            for (int j = i+1; j < list.length; j++) {
                if(minValue>list[j]){
                    minValue=list[j];
                    minIndex=j;
                }
            }
            if (minIndex!=i){
                list[minIndex]=list[i];
                list[i]=minValue;
            }
        }
    }
}
