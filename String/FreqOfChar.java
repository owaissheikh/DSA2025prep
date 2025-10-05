package String;

public class FreqOfChar {

    static void freCh(String str) {
        int ch[] = new int[26];

        for (int i = 0; i < str.length(); i++) {
            ch[str.charAt(i) - 'a']++;
        }

        for (int i = 0; i < ch.length; i++) {
            if (ch[i] > 0) {  // Only print characters that appear in the string
                System.out.println("Frequency of " + (char) (i + 'a') + " is: " + ch[i]);
            }
        }
    }

    public static void main(String[] args) {
        String name = "applee";
        freCh(name);
    }
}
