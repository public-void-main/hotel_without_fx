import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class BillGenerator{

    public static void writeBill(String fileName, String content){
        try(PrintWriter out = new PrintWriter(new FileWriter(fileName, true))){
            out.println(content);
            out.println("\n");
        } catch(IOException e){
            System.out.println(e);
        }
    }
}