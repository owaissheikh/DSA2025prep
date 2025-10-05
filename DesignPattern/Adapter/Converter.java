package DesignPattern.Adapter;

public class Converter implements JasonRead {
    XmlReader xmlReader;

    Converter(XmlReader xmlReader){
        this.xmlReader = xmlReader;
    }

    @Override
    public void readJson() {
      xmlReader.readXml();
      System.out.println("convert xml to json ...");
    }


}
