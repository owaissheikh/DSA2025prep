public class StringPalindrone {

    public static void checkPali(String str){
        // String reverseStr =  new StringBuilder(str).reverse().toString();
        String reverseStr = new StringBuilder(str).reverse().toString();
        if(str.equals(reverseStr)){
            System.out.println("y");
        }
        else{
            System.out.println("not palindrone");
        }
    }
    
    public static void main(String[] args) {
        String name = "ap";
        checkPali(name);
    }
}
