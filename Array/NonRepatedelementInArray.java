import java.util.HashSet;

public class NonRepatedelementInArray {

    public static void nonRepeating(int arr[]){
        HashSet<Integer> rep = new HashSet<>();
        for(int i=0; i<arr.length; i++){
           int count = 0;
            for(int j=0; j<arr.length; j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count>1 && !rep.contains(arr[i])){
                System.out.println(" " + arr[i]);
                rep.add(arr[i]);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {1,1,1,2,3,3,4,4,6,7};
        nonRepeating(arr);
    }
}
