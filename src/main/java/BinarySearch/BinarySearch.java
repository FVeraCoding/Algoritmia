
package BinarySearch;

import java.util.Arrays;

/**
 *
 * @author fvera
 */
public class BinarySearch {

    
    public static int binarySearch(int[] array, int target){
        
        int high = array.length - 1;
        int low = 0;
        
        while(low <= high){
            int middle = (high + low) / 2;
            
            if(array[middle] == target){
                return middle;
            }else if(array[middle] > target){
                high = middle - 1;
            }else{
                low = middle + 1;
            }
        }
        
        return -1;
    }
    
    public static void main(String args[]) {

        int target = 29;
        int[] array = {8, 11, 5, 3, 9, 29, 10, 50};
        
        System.out.println(binarySearch(array, target));

    }
}
