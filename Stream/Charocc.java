package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Charocc {

    public static void main(String[] args) {
        String name = "iloveapple";
       String[] str =  name.split("");
       System.out.println("before stream : " + Arrays.toString(str));
       List<String> result =  Arrays.stream(str)
       .collect
       (Collectors.
       groupingBy
       (Function.identity(),
       Collectors.counting())).entrySet().stream().filter(x ->x.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList());
       System.out.println(result);
    }
    
}
