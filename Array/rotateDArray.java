import java.util.Arrays;

public class rotateDArray {

    public static int[] rotate(int arr[],int d){

        int[] temp = new int[d];
        for(int i=0; i<d; i++){
            temp[i] = arr[i];
        }
        int j=0;
        for(int i = d; i<arr.length; i++){
            arr[j] = arr[i];
            j++;
        }
        int k =0;
        for(int i=arr.length-d; i<arr.length; i++){
            arr[i] = temp[k];
            k++;
        }

        return arr;

    }
 
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7};
        int d = 5;

        int result[] = rotate(arr, d);

        System.out.println(Arrays.toString(result));

    }
}
