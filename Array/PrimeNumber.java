public class PrimeNumber {

    public static void checkPrimeNumber(int n){
        int count =0;
        for(int i=1; i<=n; i++){ 
            if(n%i==0){
                count++;
            }
        }if(count == 2){
            System.out.println("number is prime");
        }else{
            System.out.println("number is not prime");
        }
    }

    public static void main(String[] args) {
        checkPrimeNumber(7);
    }
}
