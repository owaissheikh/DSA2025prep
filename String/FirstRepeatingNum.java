package String;

import java.util.HashMap;

public class FirstRepeatingNum {
    static Integer freqNumber(int arr[]){

        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int i=0; i<arr.length; i++){
            int key = arr[i];

            if(mp.containsKey(key)){
                return key;
            }
            mp.put(key,1);
        }
        return null;

    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,4,5,5};
        Integer  firsInteger =  freqNumber(arr);
        System.out.println(firsInteger);
        if(firsInteger!=null){

        }
    }
}
