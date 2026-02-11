package Streams;

import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;

public class CloudDataReader {

    public static void main(String[] args) {
        final String file = "C:\\Users\\DELL\\OneDrive\\Desktop\\Practice\\Practice\\src\\Streams\\output.json";
        String url = "https://jsonplaceholder.typicode.com/posts";
        String data = readDataFrom(url);
        System.out.println(data);

        try(FileWriter fw = new FileWriter(file)){
            fw.write(data);
        }
        catch(IOException ex){
            ex.printStackTrace();
        }
    }




    public static String readDataFrom(String cloudLocation){
        URI uri = URI.create(cloudLocation);
        try(InputStream inputStream = uri.toURL().openStream()){
            byte[] data = inputStream.readAllBytes();
            return new String(data);
        }catch (IOException ex){
            ex.printStackTrace();
            throw  new RuntimeException(ex);
        }
    }
}
