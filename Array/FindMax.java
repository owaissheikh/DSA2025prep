import java.util.Arrays;

public class FindMax {

    public static int maxElement(int arr[]){

        int largest = arr[0];

        for(int i=0; i<arr.length; i++){
            if(arr[i]>largest){
                largest = arr[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        int arr[] = {10,12,13,1,2,3,4,5};
        int max = maxElement(arr);
        System.out.println("max element is :" + max);
    }
}
