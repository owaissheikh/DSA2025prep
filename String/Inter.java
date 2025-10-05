package String;


/**
 * InnerInter
 */
 interface A {

    void add();
}

/**
 * InnerInter
 */
interface B {
void add();
    
}

public class Inter implements A,B{
    public static void main(String[] args) {
        Inter i = new Inter();
        i.add();
    }

    @Override
    public void add() {
       System.out.println("Calling from Intern A");
    }
}

