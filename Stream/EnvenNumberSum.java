package Stream;

import java.util.Arrays;
import java.util.stream.Stream;

public class EnvenNumberSum {
    public static void main(String[] args) {
        
        int arr[] = {1,2,3,4,5,6};
        int sum = Arrays.stream(arr).filter(f-> f%2==0).sum();
        System.out.println(sum);
    }
}
