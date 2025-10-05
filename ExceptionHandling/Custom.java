public class Custom {
    public static void main(String[] args) {
        
    }
}

/**
 * InnerCustom
 */
 class InnerCustom {

    void file(){
        int a =100;
        int b =0;

        int d = a/b;
    }
}

/**
 * InnerCustom_1
 */
 class MyException extends RuntimeException {
    String message;
    MyException(String message){
    }
}