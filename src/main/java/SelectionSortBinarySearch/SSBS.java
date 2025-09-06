package SelectionSortBinarySearch;

import java.util.Arrays;

public class SSBS {

    public static int[] selectionSort(int[] array) {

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

        return array;
    }

    public static int binarySearch(int[] array, int target) {
        int high = array.length - 1;
        int low = 0;

        while (low <= high) {
            int middle = (high + low) / 2;

            if (array[middle] == target) {
                return middle;
            } else if (array[middle] > target) {
                high = middle - 1;
            } else {
                low = middle + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arrayDesordenado = {3, 8, 27, 9, 32, 45, 6, 14};

        int[] arrayOrdenado = selectionSort(arrayDesordenado);
        
         int target = 32;

        System.out.println("Array ordenado: "+Arrays.toString(arrayOrdenado));
        System.out.println(binarySearch(arrayOrdenado, target));

    }
}
