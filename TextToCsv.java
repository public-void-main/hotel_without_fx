import java.io.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TextToCsv {

    public static void appendToTextFile(String fileName, String header, String... values){
        try{
            File file = new File(fileName);
            boolean fileExists = file.exists();

            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter out = new PrintWriter(bw);

            // Write header only if file did not exist
            if(!fileExists){
                out.println(header);
            }

            String to_csv = Stream.of(values).collect(Collectors.joining(","));
            out.println(to_csv);

            out.flush();
            out.close();

        }catch(IOException e){
            System.out.println(e);
        }
    }
}