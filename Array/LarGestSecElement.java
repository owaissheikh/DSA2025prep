import java.util.Arrays;

public class LarGestSecElement {

    public static int seclargestElement(int arr[]){
            Arrays.sort(arr);
            int largest = arr[arr.length-1];
            int secLargest =0;
        for(int i=arr.length-2; i>=0; i--){
            if(arr[i]!=largest){
                secLargest = arr[i];
                break;
            }
        }
        return secLargest;
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,7,7,5};// 1,2,3,4,5,7,7
        int sec =seclargestElement(arr);
        System.out.println("secound largest element is :" + sec);
    }
}
