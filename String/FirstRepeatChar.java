package String;

import java.util.Arrays;
import java.util.HashMap;

public class FirstRepeatChar {

    static Character charrepeat(String name){
        
       char[] chararry =  name.toCharArray();

       HashMap<Character,Integer> checkRep = new HashMap<>();

       for(int i=0; i<chararry.length; i++){
            char key = chararry[i];
            if(checkRep.containsKey(key)){
                return key;
            }
            checkRep.put(key,1);
       }
    return null;
       
        
    }

    public static void main(String[] args) {
        String name = "My name is owaish";
        String newString = name.replace(" ", "");
       String lower =  newString.toLowerCase();
        char c = charrepeat(lower);
        System.out.println(c);
    }
}
