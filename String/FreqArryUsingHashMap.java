package String;

import java.util.HashMap;
import java.util.Map;

public class FreqArryUsingHashMap {
    static void freq(int arr[]) {
        HashMap<Integer, Integer> mpp = new HashMap<>();

        // Use the length of the input array in the loop
        for (int i = 0; i < arr.length; i++) {
            int key = arr[i];
            int freq = mpp.getOrDefault(key, 0);
            mpp.put(key, freq + 1);
        }

        // Iterate over the HashMap to print the frequencies
        for (Map.Entry<Integer, Integer> entry : mpp.entrySet()) {
            System.out.println("Frequency of " + entry.getKey() + " is: " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 3, 2, 1};
        freq(arr);
    }
}
