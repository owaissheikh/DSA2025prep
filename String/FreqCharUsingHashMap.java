package String;

import java.util.HashMap;
import java.util.Map;

public class FreqCharUsingHashMap {
    static void freqChar(String name){
        
        HashMap<Character,Integer> mpp = new HashMap<>();
        char[] charArray = name.toCharArray();

        for(int i=0; i<name.length(); i++){
            char key = charArray[i];
            int freq = mpp.getOrDefault(key, 0);
            mpp.put(key, freq+1);
        }
        for(Map.Entry<Character,Integer> entry : mpp.entrySet()){
            System.out.println("key is " + entry.getKey() +  " frq is : " + entry.getValue());
        }
    }
    public static void main(String[] args) {
        String name = "apple";
        freqChar(name);

    }
}
