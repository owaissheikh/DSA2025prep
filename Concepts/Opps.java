package Concepts;

// Define the InnerOpps interface
interface InnerOpps {
    default int add(int a, int b) {
        return a + b;
    }

    void display();
}

// Implement the InnerOpps interface in the Opps class
public class Opps implements InnerOpps {
    public static void main(String[] args) {
        Opps opps = new Opps();
        System.out.println("Addition: " + opps.add(5, 10));
        opps.display();
    }

    @Override
    public void display() {
        System.out.println("Display method called");
    }
}
