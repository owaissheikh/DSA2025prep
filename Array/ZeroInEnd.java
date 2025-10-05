import java.util.ArrayList;
import java.util.Arrays;

public class ZeroInEnd {

    public static int[] zeroInEnd(int arr[]) {
        int length = arr.length;
        ArrayList<Integer> arrayList = new ArrayList<>();

        // Add all non-zero elements to arrayList
        for (int i = 0; i < length; i++) {
            if (arr[i] != 0) {
                arrayList.add(arr[i]);
            }
        }

        // Create a new result array
        int[] result = new int[length];
        int i = 0;

        // Copy non-zero elements from arrayList to result using a normal for loop
        for (int j = 0; j < arrayList.size(); j++) {
            result[i++] = arrayList.get(j);
        }

        // Remaining elements in result are already 0s

        return result;
    }

    public static void main(String[] args) {
        int arr[] = {0, 0, 2, 4, 0, 4, 5, 6, 0};
        int result[] = zeroInEnd(arr); // Correct method call
        System.out.println(Arrays.toString(result)); // Output the modified array
    }
}
