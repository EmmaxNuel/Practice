package FilesAndIoStreams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Example {
    public static void main(String[] args) {
        try{
            String fileLocation = "C:\\Users\\DELL\\OneDrive\\Desktop\\TestingIo";
            Path path = Paths.get(fileLocation);
            Files.deleteIfExists(path);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
