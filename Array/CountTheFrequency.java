public class CountTheFrequency {

    public static void frecount(int arr[]){
        int temp[] = new int[50];

        for(int i=0; i<arr.length; i++){
            temp[arr[i]]++;
        }
        for(int i=0; i<temp.length; i++){
            if(temp[i]!=0)
            System.out.println("freq of " +i+ " is :" + temp[i]);
        }
    }

    public static void main(String[] args) {
        int arr[] = {1,2,2,3,4,5,4,6,6,7,8};
        frecount(arr);

    }
}
