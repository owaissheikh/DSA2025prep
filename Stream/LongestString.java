package Stream;

import java.util.Arrays;


public class LongestString {
    public static void main(String[] args) {
        String [] array = {"java","spring","microservice","kafka"};
        String ar = Arrays.stream(array).reduce((word1,word2)-> word1.length()>word2.length()?word1:word2).get();
        System.out.println(ar);

    //     String arr = "javainterview";
    //    String[] ch =  arr.split("");
    //    Arrays.stream(ch).c

    }
}
