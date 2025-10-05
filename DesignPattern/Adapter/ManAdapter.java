package DesignPattern.Adapter;

public class ManAdapter {
    public static void main(String[] args) {
        XmalSoftware s = new XmalSoftware();
        Converter c = new Converter(s);
        c.readJson();
    }
}
