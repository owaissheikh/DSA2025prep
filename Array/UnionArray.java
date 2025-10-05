import java.util.HashSet;
import java.util.Set;

public class UnionArray {
    
    public static int[] union(int arr[], int arr1[]) {
        Set<Integer> set = new HashSet<>();

        // Add elements from the first array
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        // Add elements from the second array
        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }

        // Convert the set to an array
        int result[] = new int[set.size()];
        int i = 0;
        for (int num : set) {
            result[i++] = num;
        }

        return result;
    }

    public static void main(String[] args) {
        int arr[] = {1, 1, 2, 3, 4, 5};
        int arr1[] = {2, 3, 4, 4, 5, 6};

        int ar[] = union(arr, arr1);
        for (int i : ar) {
            System.out.println(i);
        }
    }
}
