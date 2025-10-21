package chapter07;

public class Intro {
    public static void main(String[] args) {
        int[] numberArray;

        //The paging file is too small for this operation to complete
        //numberArray=new int[2000000000];

        double[] myList = new double[5];
        myList[0] = 1.0;
        myList[1] = 4.2;
        myList[2] = 3.6;
        myList[3] = 564.2;
        myList[4] = 45.9;

        //out of bounds
        //myList[5] = 435.9;

        double[] myList1 = {1.4, 5.3, 2.6, 6.9};

        //this statement is wrong
//        double[] myList2;
//        myList2 = {1.4, 5.3, 2.6, 6.9};

        char[] city = {'D', 'a', 'l', 'l', 'a', 's'};
        System.out.println(city);

        double total = 0;
        for (int i = 0; i < myList.length; i++) {
            total += myList[i];
        }


        double max = myList1[0];
        for (int i = 0; i < myList1.length; i++) {
            if (myList1[i] > max)
                max = myList1[i];
        }

        double max1 = myList[0];
        int indexOfMax = 0;
        for (int i = 0; i < myList.length; i++) {
            if (myList[i] > max) {
                max1 = myList[i];
                indexOfMax = i;
            }

        }

    }
}
