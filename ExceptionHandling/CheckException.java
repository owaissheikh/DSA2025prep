import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class CheckException {

   public static  void file() throws FileNotFoundException, IOException{
        try(FileInputStream f = new FileInputStream("/ahdhd")){
        }
    }
    public static void main(String[] args) {
        try{
            file();
        }catch(FileNotFoundException e){
        System.out.println(e);
        }catch(IOException i){
            System.out.println(i);
        }
    }
    }
