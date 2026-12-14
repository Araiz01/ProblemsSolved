public class countZeroesAndOnesInArray {

    /*
     * First, we store the length of the array because we will need the total
     * number of elements to calculate the number of zeroes later.
     *
     * We initialize sum to 0. Since the array contains only zeroes and ones,
     * adding all its elements gives us the total number of ones. Zeroes do not
     * affect the sum because adding 0 does not change its value.
     *
     * We iterate through the entire array and keep adding each element to sum.
     * By the end of the loop, sum contains the total count of ones.
     *
     * We calculate the number of zeroes by subtracting the sum from the
     * total array length. This works because the array contains only zeroes
     * and ones, so every element that is not a one must be a zero.
     *
     * Finally, we print the calculated number of zeroes and ones.
     */

    public static void doCountZeroesAndOnesInArray1(int[] arr){
        int len = arr.length;
        int sum = 0;

        for(int i=0; i<len; i++){
            sum += arr[i];
        }

        System.out.printf("Number of Zeroes: %d.\n", len-sum);
        System.out.printf("Number of Ones: %d.", sum);

    }

    /*
     * First, we store the length of the array so we know how many elements
     * we need to iterate through.
     *
     * We initialize two separate counters, ones and zero, to keep track of
     * how many zeroes and ones we encounter while traversing the array.
     *
     * We iterate through the entire array and check each element individually.
     * If the current element is 0, we increment the zero counter by 1.
     * If the current element is 1, we increment the ones counter by 1.
     *
     * We use else if because an element cannot be both 0 and 1, so there is
     * no need to perform the second comparison if the first condition is true.
     *
     * Unlike the previous approach, where we used the sum of all elements
     * to calculate the counts, here we explicitly count each occurrence.
     * This also means elements other than 0 and 1 are simply ignored.
     *
     * Finally, we print the total number of zeroes and ones found in the array.
     */

    public static void doCountZeroesAndOnesInArray2(int[] arr){
        int len = arr.length;
        int ones = 0, zero = 0;

        for(int i=0; i<len; i++){
            if(arr[i] == 0) zero++;
            else if(arr[i] == 1) ones++;
        }

        System.out.printf("Number of Zeroes: %d.\n", zero);
        System.out.printf("Number of Ones: %d.", ones);
    }

    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 1, 0, 0, 0};

        doCountZeroesAndOnesInArray2(arr);
    }
}
