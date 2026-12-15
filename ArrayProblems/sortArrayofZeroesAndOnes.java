public class sortArrayofZeroesAndOnes {

    /*
     * First, we store the length of the array so we know its boundaries.
     *
     * We initialize two pointers: i starts at the beginning of the array
     * and j starts at the end. Our goal is to move all zeroes towards the
     * left side and all ones towards the right side.
     *
     * We continue the process as long as i is less than j because once
     * both pointers meet or cross each other, all elements have been
     * placed in their correct positions.
     *
     * Inside the loop, we check whether the element at index i is 1.
     * If it is, we swap it with the element at index j because we want
     * ones to move towards the right side of the array.
     *
     * After the swap, we decrement j because the element that was at
     * the rightmost position has now been placed on the left side.
     * We can therefore consider that rightmost position processed.
     *
     * If the element at index i is 0, we simply increment i because
     * zero is already in the correct section of the array and does not
     * need to be moved.
     *
     * By following this approach, we gradually move zeroes towards the
     * beginning and ones towards the end without using an additional array.
     *
     * Finally, we return the modified array.
     */

    public static int[] doSortArrayofZeroesAndOnes1(int[] arr){
        int len = arr.length;
        int i=0, j=len-1;

        while(i<j){
            if(arr[i] == 1){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j--;
            }
            else i++;
        }

        return arr;
    }

    /*
     * First, we store the length of the array so we know the total number
     * of elements we need to process.
     *
     * We initialize sum to 0 and traverse the entire array, adding each
     * element to sum. Since the array contains only zeroes and ones,
     * adding all elements gives us the total number of ones because zeroes
     * do not contribute anything to the sum.
     *
     * We initialize temp to 0 because it will act as an index pointer
     * that keeps track of where we should place the next element in the array.
     *
     * We calculate the number of zeroes by subtracting the total number
     * of ones (sum) from the array length. This works because every element
     * must be either 0 or 1.
     *
     * In the first while loop, we overwrite the beginning of the array
     * with zeroes until all the calculated zeroes have been placed.
     * We increment temp after every insertion so that the next zero
     * is placed at the next available index.
     *
     * Once all zeroes have been placed, we use the second while loop
     * to fill the remaining positions with ones. We continue until sum
     * reaches 0 because sum originally represents the total number of ones.
     * We again increment temp after every insertion to move to the next index.
     *
     * By counting the occurrences first and then overwriting the array,
     * we arrange all zeroes before all ones without needing an additional array.
     *
     * Finally, we return the modified array.
     */

    public static int[] doSortArrayofZeroesAndOnes2(int[] arr){
        int len = arr.length;
        int sum = 0;

        for(int i=0; i<len; i++){
            sum += arr[i];
        }

        int temp = 0;
        int zeroes = len - sum;
        while(zeroes != 0){
            arr[temp++] = 0;
            zeroes--;
        }

        while(sum != 0){
            arr[temp++] = 1;
            sum--;
        }


        return arr;
    }

}
