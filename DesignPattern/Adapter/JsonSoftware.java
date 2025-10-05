package DesignPattern.Adapter;

public class JsonSoftware implements JasonRead {

    @Override
    public void readJson() {
     System.out.println("read json ......");
    }
    
}
