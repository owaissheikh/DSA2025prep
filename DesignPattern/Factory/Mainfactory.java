package DesignPattern.Factory;

public class Mainfactory {
    public static void main(String[] args) {
        Laptop l = LaptopFactory.geLaptop("secured");
        l.laptopSpec();
    }
}
