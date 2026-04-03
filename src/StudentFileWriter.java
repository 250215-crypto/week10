import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class StudentFileWriter {
    public static void main(String[] args){
        File file=new File ("students.txt");
        if (file.exists()){
            System.out.println("warning! the file exists");
        }
        try (PrintWriter writer=new PrintWriter(new FileWriter(file))){
            writer.println("Ali Karimov 3.85 compsci");
            writer.println("Ald Bigamot 3.70 Calc");
            writer.println("Alr Bigamot 3.67 math");
            writer.println("Aly Bigamot 3.17 Science");
            writer.println("Alo Bigamot 3.25 Art");
            System.out.println("file written succesfully");
        }catch(IOException e){
            System.out.println("eror writing file: "+e.getMessage());
        }
    }
}
