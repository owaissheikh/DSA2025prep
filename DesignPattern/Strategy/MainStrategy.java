package DesignPattern.Strategy;

public class MainStrategy {
    public static void main(String[] args) {
        ApplyDiscount ap = new ApplyDiscount(new FlatDiscount());
        ap.setDiscount(new FlatDiscount());
        ap.getDiscount();
    }
}
