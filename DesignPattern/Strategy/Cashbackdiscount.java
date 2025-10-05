package DesignPattern.Strategy;

public class Cashbackdiscount implements StrategyDiscount {

    @Override
    public void discount() {
        System.out.println("you will get the cashback discount upto 100rs");
    }
    
}
