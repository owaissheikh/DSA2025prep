public class PalindroneNumber {
    public static void palindrone(int number){

        int rev = 0;
        int original = number;
        while (number>0) {
            int LastDgit = number%10;
            rev = rev*10+LastDgit;
            number = number/10;
        }
        if(original == rev){
            System.out.println("number is palindrone");
        }else{
            System.out.println("number is not palindrone");
        }

    }
    public static void main(String[] args) {
        palindrone(121);
    }
}
