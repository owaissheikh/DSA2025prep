/**
 * RightRotate
 */
public class RightRotate {

    public static int[] rightrotate(int arr[], int d) {
        int temp[] = new int[d];
        int length = arr.length;

        // Step 1: Copy the last 'd' elements to the temp array
        for (int i = 0; i < d; i++) {
            temp[i] = arr[length - d + i];
        }

        // Step 2: Shift the rest of the array elements to the right by 'd' positions
        for (int i = length - 1; i >= d; i--) {
            arr[i] = arr[i - d];
        }

        // Step 3: Copy the elements from temp back to the beginning of the array
        for (int i = 0; i < d; i++) {
            arr[i] = temp[i];
        }

        return arr;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int n = 2;
        int result[] = rightrotate(arr, n);
        for (int i : result) {
            System.out.println(i);
        }
    }
}
