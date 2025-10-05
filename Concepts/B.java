package Concepts;

public class B extends A{
    public void childtmethod(){
        System.out.println("I am child class");
      }  
      public static void main(String[] args) {
        A a = new B();
        a.parentmethod();
      }
}
