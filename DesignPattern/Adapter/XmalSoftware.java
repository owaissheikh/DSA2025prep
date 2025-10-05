package DesignPattern.Adapter;

public class XmalSoftware implements XmlReader{

    @Override
    public void readXml() {
       System.out.println("reading xml....");
    }
}
