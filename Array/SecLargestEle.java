public class SecLargestEle {
    public static int seclargestElement(int arr[]){
        if (arr.length < 2) {
            return -1; // Returning -1 if there are less than 2 elements
        }

        int largest = arr[0];
        int secLargest = -1;

        // Finding the largest element
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }

        // Finding the second largest element
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > secLargest && arr[i] != largest){
                secLargest = arr[i];
            }
        }
        
        return secLargest;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 7, 7, 5}; // Example array
        int sec = seclargestElement(arr);
        System.out.println("Second largest element is: " + sec);
    }
}
