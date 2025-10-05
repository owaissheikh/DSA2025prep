
@FunctionalInterface
interface Interf {
    void display();  
    default void title(){
        System.out.println("I am calling from interface");
    }
    default void title1(){
        System.out.println("I am calling from title 1");
    }

    static void testStatic(){
        System.out.println("I am static");
    }
} 

/**
 * InnerInterf
 */
public class Aa implements Interf{



    public static void main(String[] args) {
        Aa a = new Aa();
        a.title();
        a.title1();
        Interf.testStatic();
    }
}
