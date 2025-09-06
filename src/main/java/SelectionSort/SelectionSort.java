package SelectionSort;

import java.util.Arrays;


public class SelectionSort {

    public static void main(String[] args) {

        int[] array = new int[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * (10 - 1 + 1) + 1);
        }

        System.out.println(Arrays.toString(array));

        for (int i = 0; i < array.length; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            int aux = array[i];
            array[i] = array[minIndex];
            array[minIndex] = aux;

        }

        System.out.println(Arrays.toString(array));

    }
}
