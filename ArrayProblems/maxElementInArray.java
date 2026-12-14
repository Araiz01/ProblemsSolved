public class maxElementInArray {

    /*
     * We initialize max with Integer.MIN_VALUE instead of 0 because the array
     * might contain negative numbers. Starting with the smallest possible
     * integer ensures that even an array containing only negative values
     * can be processed correctly.
     *
     * We store the length of the array so we know how many elements we need
     * to traverse.
     *
     * If the array is empty, we return 0 because there is no element available
     * to identify as the maximum. If the array contains only one element,
     * that element is automatically the maximum, so we return it directly.
     *
     * We then iterate through the entire array and compare each element with
     * our current max value. If the current element is greater than max,
     * we update max with that element.
     *
     * This way, max always holds the largest element encountered so far.
     * After traversing the entire array, max will contain the largest
     * element present in the array.
     *
     * Finally, we return max.
     */

    public static int findMaxElementInArray(int[] arr){
        int max = Integer.MIN_VALUE;
        int len = arr.length;

        if(len == 0) return 0;
        if(len == 1) return arr[0];

        for(int i=0; i<len; i++){
            if(arr[i] > max) max = arr[i];
        }

        return max;
    }
}