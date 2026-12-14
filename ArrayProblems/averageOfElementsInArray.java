public class averageOfElementsInArray {
    public static double doAverageOfElementsInArray(int[] arr){
        double sum = 0;

        int len = arr.length;
        if(len == 0) return 0;
        if(len == 1) return (double) arr[0];

        for(int i=0; i<len; i++){
            sum += arr[i];
        }

        return sum/len;
    }
}
