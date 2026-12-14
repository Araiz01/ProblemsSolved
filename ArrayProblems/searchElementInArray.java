public class searchElementInArray {

    /*
     * First, we store the length of the array so we know the boundaries
     * within which we need to search.
     *
     * We then traverse the entire array one element at a time, starting
     * from index 0. This approach is called Linear Search because we
     * check each element sequentially until we find what we are looking for.
     *
     * During each iteration, we compare the current element with the target.
     * If both values match, we immediately return the current index because
     * we have found the element and there is no need to continue searching.
     *
     * If the loop completes without finding the target, it means the element
     * does not exist in the array. In that case, we return -1 to indicate
     * that no matching element was found.
     *
     * We return the index instead of the element itself because the purpose
     * of this method is to identify the position where the target exists.
     */

    public static int doSearchElementInArray(int[] nums, int target){

        int len = nums.length;
        for(int i=0; i<len; i++){
            if(nums[i] == target){
                return i;
            }
        }

        return -1;
    }
}
