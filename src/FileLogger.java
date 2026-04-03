import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

public class FileLogger {
    public static void writeLog(String filename,String message){
        PrintWriter writer=null;
        try{
            writer=new PrintWriter(new FileWriter(filename, true));
            writer.println(new Date()+"-"+message);
            throw new RuntimeException("simulated write error");
        }catch(IOException e){
            System.out.println("Logger closed");
        }
    }
    public static void main(String[] args){
        try{
            writeLog("log.txt","this is a test mes");
        }catch (RuntimeException e){
            System.out.println("error: "+e.getMessage() );
        }
    }
}
