package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicate {
    
    public static void main(String[] args) {
        String name = "javakava";
        String[] arr = {"owaish","rahul","aleem","mohammedOwaish"};

        int owaisharr[] = {1,2,3,4,5,3,77,22,88};
        Integer i =Arrays.stream(owaisharr).boxed().sorted((a,b)->(b-a)).distinct().skip(1).findFirst().get();
        System.out.println(i);


    //    String st =  Arrays.stream(arr).reduce((words,words1) -> words.length()<words1.length()?words:words1).get();
    //    System.out.println(st);

    //     // Split the string into an array of characters
    //     String[] str = name.split("");

    //     // Stream the array and count occurrences of each character
    //       Arrays.stream(str).collect(Collectors.groupingBy(Function.identity()
    //     ,Collectors.counting())).entrySet().stream()
    //     .filter(x -> x.getValue()>1).forEach(t -> System.out.println(t.getKey() +" :"+ +t.getValue()));
}
}