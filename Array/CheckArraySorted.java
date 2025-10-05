import java.util.Arrays;

public class CheckArraySorted {

    public static boolean checkArraySorted(int arr[]){
        
        for(int i=1; i<arr.length; i++){
            if(arr[i]>=arr[i-1]){
               
            }else{
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        boolean check = checkArraySorted(arr);
        if (check) {
            System.out.println("your array :" +Arrays.toString(arr)+  " sorted");
        }else{
            System.out.println("not sorted");
        }

    }
}
