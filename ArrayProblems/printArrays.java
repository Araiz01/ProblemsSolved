public class printArrays {

    /*
     * First, we store the length of the array so we know how many elements
     * we need to print.
     *
     * We check if the array is empty before trying to access any elements.
     * If its length is 0, we print an appropriate message and return because
     * there is nothing to display. This also prevents accessing an invalid index.
     *
     * We then print an opening square bracket to make the output look like
     * a standard array representation.
     *
     * We run a loop until the second-last element (len - 2) because we want
     * to print a comma and a space after every element except the last one.
     * This avoids having an unnecessary comma at the end.
     *
     * Once the loop finishes, we separately print the last element using
     * len - 1 to access its index, followed by the closing square bracket.
     *
     * Separating the last element from the loop helps us maintain clean
     * formatting without needing additional conditions inside the loop.
     */

    public static void doPrintArray(int[] arr){
        int len = arr.length;
        if(len == 0){
            System.out.println("Empty Array!");
            return;
        }

        System.out.printf("[ ");

        for(int i=0; i<len-1; i++){
            System.out.printf("%d, ", arr[i]);
        }

        System.out.printf("%d ]", arr[len-1]);
    }

    public static void main(String[] args) {
        int[] arr = {};
        doPrintArray(arr);
    }
}
