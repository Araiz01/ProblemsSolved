import java.util.List;

public class reverseArray {

    /*
     * First, we store the length of the array because we need to know how many
     * elements we have and where the last index is.
     *
     * We run a loop only until half the length of the array because reversing
     * requires swapping elements from opposite ends. Once we reach the middle,
     * all elements will already be in their correct positions.
     *
     * Inside the loop, we temporarily store the element at index i so that we
     * don't lose its value when replacing it with the element from the opposite
     * end. We then swap the two elements using len - 1 - i to access the
     * corresponding index from the right side of the array.
     *
     * We repeat this process until we reach the middle, which reverses the
     * entire array without creating another array.
     *
     * Finally, we return the modified array.
     */

    public static int[] doReverseArray1(int[] arr){
        int len = arr.length;

        for(int i=0; i<len/2; i++){
            int temp = arr[i];
            arr[i] = arr[len-1-i];
            arr[len-1-i] = temp;
        }

        return arr;
    }

    public static List<Integer> doReverseArray2(List<Integer> arr){
        int len = arr.size();

        for(int i=0; i<len/2; i++){
            int temp = arr.get(i);
            arr.set(i, arr.get(len-1-i));
            arr.set(len-1-i, temp);
        }

        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {1};

        arr = doReverseArray1(arr);
    }

}
