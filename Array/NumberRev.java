/**
 * NumberRev
 */
public class NumberRev {

    public static int reverse(int number){

        int rev = 0;

        while (number>0) {
            int LastDgit = number%10;
            rev = rev*10+LastDgit;
            number = number/10;
        }
        return rev;
    }

    public static void main(String[] args) {
        int number = 123;
        System.out.println(reverse(number));
    }
}