package DesignPattern.Strategy;

public class FlatDiscount implements StrategyDiscount{

    @Override
    public void discount() {
       System.out.println("you will get the flat discount 10% ");
    }
    
}
