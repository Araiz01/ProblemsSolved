import java.util.ArrayList;
import java.util.List;

public class threeSum {
    public static List<List<Integer>> doThreeSum(int[] arr){
        int len = arr.length;
        List<List<Integer>> sum = new ArrayList<>();

        for(int i=0; i<len; i++){
            for(int j=i+1; j<len; j++){
                for(int k=j+1; k<len; k++){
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
