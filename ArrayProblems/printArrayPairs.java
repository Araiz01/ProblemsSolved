public class printArrayPairs {
    public static void doPrintArrayPairs(int[] arr){
        int len = arr.length;

        for(int i=0; i<len; i++){
            for(int j=0; j<len; j++){
                System.out.printf("[ %d, %d ] ", arr[i], arr[j]);
            }
            System.out.println("");
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        doPrintArrayPairs(arr);
    }
}
