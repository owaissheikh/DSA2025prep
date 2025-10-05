/**
 * CubeEachNumberSum
 */
public class CubeEachNumberSum {

   public static int cubeSumEachNum(int n){

    int sum =0;

    while (n>0) {
        int LastDgit = n%10;
        sum = sum + (LastDgit*LastDgit*LastDgit);
        n = n/10;
    }
    return sum;
   }

    public static void main(String[] args) {
        
        int number = 222;
        System.out.println(cubeSumEachNum(number));
    }
}