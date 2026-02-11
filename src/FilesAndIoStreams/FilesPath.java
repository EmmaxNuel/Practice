package FilesAndIoStreams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;



public class FilesPath {
    public static void main(String[] args) {
        String fileLocation = "C:\\Users\\DELL\\OneDrive\\Desktop\\Practice\\Practice";
        String fileName = "practice.json";
        Path path = Path.of(fileLocation, fileName);
        try {
            Files.createFile(path);
        }catch (IOException ex){
            ex.printStackTrace();
        }

        String fileLocation2 = "C:\\Users\\DELL\\OneDrive\\Desktop\\Practice\\Practice";
        String fileName2 = "practice2.yaml";
        Path path2 = Path.of(fileLocation2, fileName2);
        try {
            Files.createFile(path2);
        }catch (IOException ex){
            ex.printStackTrace();
        }


    }
}
