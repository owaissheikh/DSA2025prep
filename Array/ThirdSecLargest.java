public class ThirdSecLargest {

    public static int seclargestElement(int arr[]){
        int largest = arr[0];
        int secLargest = -1;

        for(int i=1; i<arr.length; i++){
            if(arr[i]>largest){
                secLargest = largest;
                largest = arr[i];
            }
            else if(arr[i]<largest && arr[i]!=secLargest){
                secLargest = arr[i];
            }

        }
        return secLargest;
    }

    static int secSmallest(int arr[]){
        int ssmallest = arr[0];
        int smallest = Integer.MAX_VALUE;

        for(int i=1; i<arr.length; i++){
            if(arr[i]<smallest){
                ssmallest = smallest;
                smallest = arr[i];
            }else if(arr[i]!=smallest && arr[i]<ssmallest){
                ssmallest = arr[i];
            }
        }
        return smallest;
    }
    

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 7, 7, 5}; // Example array
        int secLargest = seclargestElement(arr);
        int secSmallest = secSmallest(arr);
        System.out.println("Second largest element is: " + secLargest +"\n");
        System.out.println("Sec Smallest :" + secSmallest);
    }
}
