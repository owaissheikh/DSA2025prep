import java.util.Arrays;

public class Rotate {
    public static int[] rotate(int[] arr,int n){
        int len = arr.length;
        int rotated[] = new int[len];

        for(int i=0; i<len; i++){
            rotated[(i+n) % len] = arr[i];
        }
        return rotated;
    }
    public static void main(String[] args) {
        System.out.println("Sab thik he tu Banda bada hit he ");

        int arr[] = {1,3,99,5,3,5,8};
        int[] arr2 = rotate(arr, 2);

        System.out.println(Arrays.toString(arr2));
    }
}
