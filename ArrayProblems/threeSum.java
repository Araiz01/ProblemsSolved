import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class threeSum {

    /*
     * First, we store the length of the array so we know how many elements
     * we need to consider while searching for possible triplets.
     *
     * We sort the array in ascending order before starting the search.
     * Sorting helps us identify duplicate elements easily because identical
     * values will now be placed next to each other. This allows us to skip
     * duplicate values and avoid adding the same triplet more than once.
     *
     * We create an ArrayList called sum to store all the valid triplets
     * that we find. Each triplet will be stored as a separate List<Integer>.
     *
     * We use three nested loops to explore every possible combination of
     * three elements. The outer loop selects the first element, the second
     * loop selects the second element, and the third loop selects the
     * third element.
     *
     * In the outer loop, we check whether the current element is the same
     * as the previous element. We only perform this check when i > 0
     * because the first element has no previous element to compare against.
     * If both elements are equal, we skip the current iteration because
     * we have already considered that starting value. This prevents
     * generating duplicate triplets with the same first element.
     *
     * In the second loop, we start j at i + 1 to ensure that the second
     * element always comes after the first element. This prevents reusing
     * the same index or considering the same combination in a different order.
     *
     * We check j > i + 1 before comparing the current element with the
     * previous one. This ensures that we only skip duplicates within the
     * current starting element's search. If the current value is identical
     * to the previous value, we skip it because that value has already
     * been considered as the second element.
     *
     * Similarly, the third loop starts at j + 1 so that the third element
     * always comes after the second element. This ensures that all three
     * elements come from different indices and that we do not repeat
     * combinations in a different order.
     *
     * We check k > j + 1 before comparing the current element with the
     * previous one. This skips duplicate third elements within the current
     * pair of first and second elements, preventing duplicate triplets.
     *
     * Once we have selected three elements, we add their values and check
     * whether their total equals zero. If the condition is satisfied,
     * we have found a valid triplet.
     *
     * We create a temporary ArrayList to store the three values that
     * form the valid triplet. We add arr[i], arr[j], and arr[k] to this
     * list in ascending order because the original array was sorted.
     *
     * We then add this temporary list to our main result list called sum.
     * This allows us to store multiple valid triplets instead of returning
     * immediately after finding the first one.
     *
     * Once all three loops finish exploring the possible combinations,
     * we return sum containing all the unique triplets whose elements
     * add up to zero.
     */

    public static List<List<Integer>> doThreeSum(int[] arr){
        int len = arr.length;
        Arrays.sort(arr);
        List<List<Integer>> sum = new ArrayList<>();

        for(int i=0; i<len; i++){
            if(i>0 && arr[i] == arr[i-1]) continue;
            for(int j=i+1; j<len; j++){
                if(j>i+1 && arr[j] == arr[j-1]) continue;
                for(int k=j+1; k<len; k++){
                    if(k>j+1 && arr[k] == arr[k-1]) continue;
                    if(arr[i] + arr[j] + arr[k] == 0){
                        List<Integer> temp = new ArrayList<>();
                        temp.add(arr[i]);
                        temp.add(arr[j]);
                        temp.add(arr[k]);

                        sum.add(temp);
                    }
                }
            }
        }

        return sum;

    }
}
