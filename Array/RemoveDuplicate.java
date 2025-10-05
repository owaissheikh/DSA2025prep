import java.util.ArrayList;

public class RemoveDuplicate {

    public static int[] RemoveDuplicate(int arr[]){

        ArrayList<Integer> newaArrayList = new ArrayList<>();
        newaArrayList.add(arr[0]);

        for(int i = 1; i<arr.length; i++){
            if(arr[i]!=arr[i-1]){
                newaArrayList.add(arr[i]);
            }
        }

        int result[] = new int[newaArrayList.size()];

        for(int i=0; i<newaArrayList.size(); i++){
            result[i]=newaArrayList.get(i);
        }
        return result;

    }
    public static void main(String[] args) {
        int arr[] = {1,1,2,2,2,3,3};
           int rr[] = RemoveDuplicate(arr);

           for(int i=0; i<rr.length; i++){
            System.out.println(rr[i]);
           }
    }
}
