package Stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ListOfFruits {
    public static void main(String[] args) {

         List<Integer> list = Arrays.asList(1,3,410,3,4,5);
         list.stream().max((a,b) -> (b-a)).ifPresent(n -> System.out.println(n));



    }
}
