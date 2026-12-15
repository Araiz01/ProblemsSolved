public class uniqueElementInArray {

    /*
     * First, we store the length of the array so we know how many elements
     * we need to traverse.
     *
     * We initialize unique with the first element of the array instead of 0.
     * This gives us a starting value for performing the XOR operation.
     *
     * We then traverse the remaining elements, starting from index 1,
     * and perform XOR (^) between unique and the current array element.
     * We keep updating unique with the result of each XOR operation.
     *
     * XOR has two important properties that make this approach work:
     * 1. Any number XORed with itself produces 0 (a ^ a = 0).
     * 2. Any number XORed with 0 remains unchanged (a ^ 0 = a).
     *
     * Since XOR is also commutative and associative, the order of operations
     * does not matter. Therefore, all elements that appear twice cancel each
     * other out, leaving only the element that appears once.
     *
     * Finally, we return unique, which contains the element that did not
     * have a matching duplicate.
     */

    public static int findUniqueElementInArray(int[] arr){
        int len = arr.length;
        int unique = arr[0];

        for(int i=1; i<len; i++){
            unique ^= arr[i];
        }

        return unique;
    }
}
