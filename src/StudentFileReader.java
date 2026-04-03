import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class StudentFileReader {
    public static void main(String[] args){
        File file=new File("students.txt");
        int count=0;
        try (Scanner scanner=new Scanner(file)){
            System.out.printf("%-20s %-5s %-20s\n","Name","GPA","major");
            System.out.println("______________________________");
            while (scanner.hasNext()){
                String Name=scanner.next();
                String gpa=scanner.nextDouble();
                String major=scanner.next();
                System.out.printf("%-20s %-5.2f %-20s\n",Name,gpa, major);
                count++;
            }
            System.out.println("\Total students: "+count);
        }catch(FileNotFoundException e){
            System.out.println("eror: file not found");
        }
    }
}
