package DesignPattern.Strategy;

public class ApplyDiscount {
    
    StrategyDiscount discount;

    ApplyDiscount(StrategyDiscount discount){
        this.discount = discount;
    }

     public void getDiscount(){
        discount.discount();
    }

    public void setDiscount(StrategyDiscount discount) {
        this.discount = discount;
    }
}
