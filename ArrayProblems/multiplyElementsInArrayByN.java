import java.util.ArrayList;
import java.util.List;

public class multiplyElementsInArrayByN {
    public static List<Integer> doMultiplyElementsInArrayByN (int[] arr, int n){
        int len = arr.length;
        List<Integer> finalArray = new ArrayList<>();

        for(int i=0; i<len; i++){
            finalArray.add(arr[i]*n);
        }

        return finalArray;
    }
}
