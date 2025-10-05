package Stream;

public class CountOccuranceEachElement {
    public static void main(String[] args) {
        String str = "illoovbveestring";
        int[] temp = new int[256]; // Array to store the count of each character
        char[] freq = str.toCharArray(); // Convert the string to a char array

        // Count the frequency of each character in the string
        for (char c : freq) {
            temp[c]++;
        }

        // Print the frequency of each character from 'a' to 'z'
        for (char i = 'a'; i <= 'z'; i++) {
            if (temp[i] > 0) {
                System.out.println(i + " : " + temp[i]);
            }
        }
    }
}
