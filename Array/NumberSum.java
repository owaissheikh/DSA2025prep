public class NumberSum {

   public static int numSum(int number){

        int sum =0;

        while (number>0) {
            int LastDgit = number%10;
            sum = sum+ LastDgit;
            number = number/10;
        }
        return sum;
        
    }

    public static void main(String[] args) {
        System.out.println(numSum(123));
    }
}
