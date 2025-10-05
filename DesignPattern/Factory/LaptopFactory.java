package DesignPattern.Factory;

public class LaptopFactory {
    
  public  static Laptop geLaptop(String type){
        if(type.equals("secured")){
            return new MacLaptop();
        }else if(type.equals("mostcommon")){
            return new HpLaptop();
        }
        return new DellLaptop();
    }
}
