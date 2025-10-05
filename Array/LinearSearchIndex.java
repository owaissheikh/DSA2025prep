public class LinearSearchIndex {

    public static int search(int arr[],int n){

        for(int i=0; i<arr.length; i++){
            if(arr[i]==n){
                return i;
            }
        }

        return -1;
        
    }
    public static void main(String[] args) {
        int arr[] = {1,2,10,5,6,7};
        int n=10;
        int r = search(arr, n);
        System.out.println("elemet present at index :"+ r);

    }
}
