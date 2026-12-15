public class twoSum {

    /*
     * First, we store the length of the array so we know the boundaries
     * within which we need to search for a pair of elements.
     *
     * We use two nested loops to check every possible pair of elements
     * in the array. The outer loop selects the first element, while the
     * inner loop searches for a second element to pair it with.
     *
     * We initialize j with i + 1 instead of 0 because we only want to
     * consider elements that come after the current element. This prevents
     * checking the same pair twice and also ensures that an element is
     * never paired with itself.
     *
     * For every pair, we add the elements at indices i and j and compare
     * their sum with the given target.
     *
     * If their sum matches the target, we immediately return a new integer
     * array containing the two indices. We return the indices rather than
     * the actual values because the goal is to identify the positions of
     * the two elements that form the required sum.
     *
     * If both loops finish without finding a matching pair, it means no
     * two elements in the array produce the target sum. In that case,
     * we return {-1, -1} to indicate that no valid pair was found.
     */

    public static int[] findTwoSum(int[] arr, int target){
        int len = arr.length;

        for(int i=0; i<len; i++){
            for(int j=i+1; j<len; j++){
                if(arr[i] + arr[j] == target){
                    return new int[] {i, j};
                }
            }
        }

        return new int[] {-1, -1};
    }
}
